package com.bcpraha.prj.psafs.bl.core.task;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Serializable;

import org.nustaq.serialization.FSTConfiguration;
import org.nustaq.serialization.FSTObjectOutput;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * <p>
 * Title: {@link BCcTaskDetailSerializer}
 * </p>
 * <p>
 * Description: Task detail serializer
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 05.03.2024 12:41
 */
@Component
public class BCcTaskDetailSerializer implements BCiTaskDetailSerializer {

	private static final FSTConfiguration FST_CONFIGURATION;

	static {
		FST_CONFIGURATION = FSTConfiguration.createDefaultConfiguration();
		FST_CONFIGURATION.setForceSerializable(true);
	}

	private final Logger log = LoggerFactory.getLogger(BCcTaskDetailSerializer.class);

	@Override
	public <T extends Serializable> byte[] encodeTaskParameter(BCiTaskDetail<T> aTaskDetail, T aTaskParameter) {
		ByteArrayOutputStream byteStream = new ByteArrayOutputStream();

		try {
			final FSTObjectOutput fstObjectOutput = FST_CONFIGURATION.getObjectOutput(byteStream);
			fstObjectOutput.writeObject(aTaskParameter);
			fstObjectOutput.flush();
		}
		catch (Throwable aEx) {
			log.error("Encoding of {} failed.", aTaskParameter);
			throw new IllegalStateException(aEx);
		}
		return byteStream.toByteArray();
	}

	@SuppressWarnings("unchecked")
	@Override
	public <T extends Serializable> T decodeTaskParameter(BCiTaskDetail<T> aTaskDetail, byte[] aEncodedParameter) {
		ByteArrayInputStream byteStream = new ByteArrayInputStream(aEncodedParameter);

		try {
			Object obj = FST_CONFIGURATION.getObjectInput(byteStream).readObject();

			Class<T> taskParameterClass = aTaskDetail.getTaskParameterClass();
			if (obj != null && !taskParameterClass.isAssignableFrom(obj.getClass())) {
				throw new IllegalArgumentException(
						"Unexpected parameter type for [" + aTaskDetail.getScheduledTaskType() + "+] - [" + obj.getClass() + "]. The ["
								+ taskParameterClass + "] is expected instead!");
			}

			return (T) obj;
		}
		catch (Throwable aEx) {
			log.error("Decoding of {} failed.", aEncodedParameter);
			throw new IllegalStateException(aEx);
		}
	}
}
