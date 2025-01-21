package vn.paytech.provider.gateway.config;

import java.time.Duration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.redis.connection.RedisStandaloneConfiguration;
import org.springframework.data.redis.connection.jedis.JedisClientConfiguration;
import org.springframework.data.redis.connection.jedis.JedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;

import redis.clients.jedis.JedisPoolConfig;

@Configuration
public class RedisConfig {
    @Value("${redis.host}")
    private String redisHost;

    @Value("${redis.port}")
    private int redisPort;
    
    @Value("${redis.pool.max-total:50}")
    private int maxTotal;

    @Value("${redis.pool.max-idle:30}")
    private int maxIdle;

    @Value("${redis.pool.min-idle:10}")
    private int minIdle;

    @Value("${redis.timeout:30000}")
    private int timeout;
    
    @Bean
	JedisConnectionFactory jedisConnectionFactory() {
    	
    	// Tạo pool config
        JedisPoolConfig poolConfig = new JedisPoolConfig();
        poolConfig.setMaxTotal(maxTotal);
        poolConfig.setMaxIdle(maxIdle);
        poolConfig.setMinIdle(minIdle);
        poolConfig.setTestOnBorrow(true); // Kiểm tra kết nối khi mượn từ pool
        poolConfig.setTestWhileIdle(true); // Kiểm tra định kỳ kết nối nhàn rỗi
        poolConfig.setTimeBetweenEvictionRuns(Duration.ofSeconds(30)); // Thay thế setTimeBetweenEvictionRunsMillis
        poolConfig.setMinEvictableIdleTime(Duration.ofMinutes(1)); // Thay thế setMinEvictableIdleTimeMillis

        // Tạo client config
        JedisClientConfiguration clientConfig = JedisClientConfiguration.builder()
                .connectTimeout(java.time.Duration.ofMillis(timeout))
                .usePooling().poolConfig(poolConfig)
                .build();
    	
	    RedisStandaloneConfiguration config = new RedisStandaloneConfiguration(redisHost, redisPort);
	    //config.setPassword(RedisPassword.of("yourRedisPasswordIfAny"));
	    return new JedisConnectionFactory(config, clientConfig);
	}
	

	@Bean
	@Primary
	public RedisTemplate<String, Object> redisTemplate() {
		RedisTemplate<String, Object> template = new RedisTemplate<String, Object>();
		template.setConnectionFactory(jedisConnectionFactory());
		return template;
	}


//    @Bean
//    public LettuceConnectionFactory redisConnectionFactory() {
//        // Tạo Standalone Connection tới Redis
//        return new LettuceConnectionFactory(new RedisStandaloneConfiguration(redisHost, redisPort));
//    }
//
//    @Bean
//    @Primary
//    public RedisTemplate<Object, Object> redisTemplate(RedisConnectionFactory redisConnectionFactory) {
//        // tạo ra một RedisTemplate
//        // Với Key là Object
//        // Value là Object
//        // RedisTemplate giúp chúng ta thao tác với Redis
//        RedisTemplate<Object, Object> template = new RedisTemplate<>();
//        template.setConnectionFactory(redisConnectionFactory);
//        return template;
//    }
}