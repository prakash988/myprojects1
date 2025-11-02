package com.bcpraha.prj.hdsm.bl.common.util;

import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;

import org.quartz.impl.jdbcjobstore.MSSQLDelegate;

import com.bcpraha.common.spring.common.scheduling.jobstore.BCsQuartzJobStoreUtils;

/**
 * <p>
 * Title: {@link BCcQuartzMSSQLDelegate}
 * </p>
 * <p>
 * Description: BCcQuartzMSSQLDelegate
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 7/7/2020 9:47 AM
 */
public class BCcQuartzMSSQLDelegate extends MSSQLDelegate {
	public BCcQuartzMSSQLDelegate() {
	}

	protected Map<?, ?> convertFromProperty(Properties aProperties) throws IOException {
		Map<Object, Object> map = new HashMap();
		Iterator var3 = aProperties.entrySet().iterator();

		while(var3.hasNext()) {
			Map.Entry<Object, Object> entry = (Map.Entry)var3.next();
			map.put(entry.getKey(), BCsQuartzJobStoreUtils.deserializeValue(entry.getValue()));
		}

		return map;
	}

	protected Properties convertToProperty(Map<?, ?> aData) throws IOException {
		Properties properties = new Properties();
		Iterator var3 = aData.entrySet().iterator();

		while(var3.hasNext()) {
			Map.Entry<?, ?> entry = (Map.Entry)var3.next();
			Object key = entry.getKey();
			Object val = entry.getValue() == null ? "" : BCsQuartzJobStoreUtils.serializeValue(entry.getValue());
			if (!(key instanceof String)) {
				throw new IOException("JobDataMap keys/values must be Strings when the 'useProperties' property is set.  offending Key: " + key);
			}

			if (!(val instanceof String)) {
				throw new IOException("JobDataMap values must be Strings when the 'useProperties' property is set.  Key of offending value: " + key);
			}

			properties.put(key, val);
		}

		return properties;
	}
}
