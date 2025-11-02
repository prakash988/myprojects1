package com.bcpraha.prj.psafs.bl.core.hazelcast;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import org.apache.commons.pool2.BasePooledObjectFactory;
import org.apache.commons.pool2.ObjectPool;
import org.apache.commons.pool2.PooledObject;
import org.apache.commons.pool2.impl.DefaultPooledObject;
import org.apache.commons.pool2.impl.GenericObjectPool;
import org.apache.commons.pool2.impl.GenericObjectPoolConfig;
import org.nustaq.serialization.FSTConfiguration;
import org.nustaq.serialization.FSTObjectOutput;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.hazelcast.nio.serialization.ByteArraySerializer;

/**
 * <p>
 * Title: {@link BCcHazelcastObjectSerializer}
 * </p>
 * <p>
 * Description: Default hazelcast object serializer
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>tPool
 *
 * @author simon.kohout
 * @date 16.09.2022 1:10
 */
public class BCcHazelcastObjectSerializer implements ByteArraySerializer<Object> {

	private final Logger log = LoggerFactory.getLogger(this.getClass());

	private final ObjectPool<FSTConfiguration> objectPool;

	/**
	 * @param aMinPoolSize min idle
	 * @param aMaxIdlePoolSize max idle
	 * @param aMaxPoolSize max total
	 */
	public BCcHazelcastObjectSerializer(int aMinPoolSize, int aMaxIdlePoolSize, int aMaxPoolSize) {

		GenericObjectPoolConfig<FSTConfiguration> config = new GenericObjectPoolConfig<>();
		config.setMinIdle(aMinPoolSize);
		config.setMaxIdle(aMaxIdlePoolSize);
		config.setMaxTotal(aMaxPoolSize);
		config.setFairness(true);

		GenericObjectPool<FSTConfiguration> pool = new GenericObjectPool<>(new BCcFSTConfigurationFactory());
		pool.setConfig(config);
		pool.setBlockWhenExhausted(true);

		objectPool = pool;
	}

	@Override
	public void destroy() {
		objectPool.close();
		ByteArraySerializer.super.destroy();
	}

	@Override
	public byte[] write(Object aObject) {

		ByteArrayOutputStream byteStream = new ByteArrayOutputStream(1024);
		FSTConfiguration fstConfiguration = null;

		try {
			fstConfiguration = BCsCommonUtils.logExceedingExpectedExecutionTime(
					objectPool::borrowObject,
					"FST write serializer pooling",
					log,
					100);

			final FSTObjectOutput fstObjectOutput = fstConfiguration.getObjectOutput(byteStream);
			fstObjectOutput.writeObject(aObject);
			fstObjectOutput.flush();
		}
		catch (Exception e) {
			throw new IllegalStateException("Serialization failed", e);
		}
		finally {
			if (fstConfiguration != null) {
				try {
					objectPool.returnObject(fstConfiguration);
				}
				catch (Exception aE) {
					log.error("Object pool error", aE);
				}
			}
		}

		return byteStream.toByteArray();
	}

	@Override
	public Object read(byte[] aBuffer) {
		ByteArrayInputStream byteStream = new ByteArrayInputStream(aBuffer);
		FSTConfiguration fstConfiguration = null;
		try {
			fstConfiguration = BCsCommonUtils.logExceedingExpectedExecutionTime(
					objectPool::borrowObject,
					"FST read serializer pooling",
					log,
					100);

			return fstConfiguration.getObjectInput(byteStream).readObject();
		}
		catch (Exception e) {
			throw new IllegalStateException("Deserialization failed", e);
		}
		finally {
			if (fstConfiguration != null) {
				try {
					objectPool.returnObject(fstConfiguration);
				}
				catch (Exception aE) {
					log.error("Object pool error", aE);
				}
			}
		}

	}

	@Override
	public int getTypeId() {
		return 101;
	}

	private class BCcFSTConfigurationFactory extends BasePooledObjectFactory<FSTConfiguration> {

		@Override
		public FSTConfiguration create() {
			log.debug("Creating new FST serializer");
			FSTConfiguration fstConfiguration = FSTConfiguration.createDefaultConfiguration();
			fstConfiguration.setForceSerializable(true);
			return fstConfiguration;
		}

		@Override
		public PooledObject<FSTConfiguration> wrap(FSTConfiguration aObject) {
			return new DefaultPooledObject<>(aObject);
		}

		@Override
		public void destroyObject(PooledObject<FSTConfiguration> aObject) throws Exception {
			log.debug("Destroying FST serializer");
			super.destroyObject(aObject);
		}
	}

}