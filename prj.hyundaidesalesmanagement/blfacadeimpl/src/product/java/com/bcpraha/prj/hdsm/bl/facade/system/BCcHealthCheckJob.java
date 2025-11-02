package com.bcpraha.prj.hdsm.bl.facade.system;

import java.io.File;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.Map;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.util.FileSize;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.bcpraha.common.spring.common.scheduling.job.BCcAbstractScheduledJob;
import com.bcpraha.prj.hdsm.bl.core.system.BCiHealthCheckEmailCore;
import com.bcpraha.prj.hdsm.bl.facade.common.job.BCcCommonSessionScheduledJob;

/**
 * <p>
 * Title: {@link BCcHealthCheckJob}
 * </p>
 * <p>
 * Description: Non-transactional job implementation for notifying problems with reached minimum
 * free size limit on the hard-disk partitions.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 09.09.2020 13:33
 */
@Service
public class BCcHealthCheckJob extends BCcCommonSessionScheduledJob {

	@Autowired
	private BCiHealthCheckEmailCore healthCheckEmailCore;

	// the searched HDDs might be set by the method setPartitions
	private File[] files = File.listRoots();
	private FileSize minSizeLimit = null;

	@Override
	protected void executeJob() {

		Map<File, String> map = new HashMap<File, String>();
		for (int i = 0; i < files.length; i++) {
			File file = files[i];
			long freeBytes = file.getFreeSpace();
			if (freeBytes < minSizeLimit.getSize()) {
				map.put(file, convertToGB(freeBytes));
			}
		}

		if (map.size() > 0) {
			String msg = "The following partitions have reached the low threshold size limit of " + convertToGB(minSizeLimit.getSize()) + ": "
					+ map.toString();
			logMessage(msg, Level.WARN);

			try {
				healthCheckEmailCore.sendEmails(msg);
			}
			catch (Exception aE) {
				aE.printStackTrace();
			}
		}
	}

	/**
	 * @param aByteSize byte size
	 * @return converted text in GBs
	 */
	private String convertToGB(long aByteSize) {
		return new BigDecimal(aByteSize).divide(new BigDecimal(1024 * 1024 * 1024), 2, RoundingMode.HALF_UP) + "GB";
	}

	@Override
	protected String getJobName() {
		return "FreeSizeLimitNotifierJob";
	}

	/**
	 * @param aMinSizeLimit minimum size in KB, MB or GB. When the detected free size is smaller than
	 *        the specified value, a notification email is sent.
	 */
	public void setMinSizeLimit(String aMinSizeLimit) {
		minSizeLimit = FileSize.valueOf(aMinSizeLimit);
	}

	/**
	 * @param aPartitions comma delimited simple root partition names to be checked (eg. "C,D"). When
	 *        set to null, all root partitions are checked.
	 */
	public void setPartitions(String aPartitions) {
		String[] names = StringUtils.commaDelimitedListToStringArray(aPartitions);
		if (names != null && names.length > 0) {
			files = new File[names.length];
			for (int i = 0; i < names.length; i++) {
				files[i] = new File(names[i] + ":");
			}
		}
	}

}
