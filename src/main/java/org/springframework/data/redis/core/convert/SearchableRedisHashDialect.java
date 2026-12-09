package org.springframework.data.redis.core.convert;

import org.springframework.core.convert.ConversionService;
import org.springframework.data.convert.CustomConversions;
import org.springframework.data.redis.core.PartialUpdate;
import org.springframework.data.redis.core.mapping.RedisMappingContext;

public class SearchableRedisHashDialect implements HashDialect {

	private static final char SEPARATOR = ',';

	private final RedisMappingContext mappingContext;
	private final ConversionService conversionService;
	private final RedisDocumentTypeMapper typeMapper;
	private final CustomConversions customConversions; // would we allow these?

	public SearchableRedisHashDialect(RedisConverter converter) {
		this.mappingContext = converter.getMappingContext();
		this.conversionService = converter.getConversionService();
		this.typeMapper = converter.getTypeMapper();
		this.customConversions = converter.getCustomConversions();
	}

	@Override
	public RedisDocument read(Class<?> type, Bucket source) {
		return null;
	}

	@Override
	public void write(RedisDocument source, Bucket sink) {

	}

	@Override
	public void write(PartialUpdate<?> source, Bucket sink) {

	}

	@Override
	public boolean belongsTo(String field, String path) {
		return false;
	}
}
