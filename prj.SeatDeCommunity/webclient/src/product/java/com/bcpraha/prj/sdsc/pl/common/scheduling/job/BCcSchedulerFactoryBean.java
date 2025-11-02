package com.bcpraha.prj.sdsc.pl.common.scheduling.job;

import org.quartz.SchedulerException;
import org.springframework.scheduling.quartz.SchedulerFactoryBean;

import com.bcpraha.common.util.datatype.BCsDateTimeUtils;

/**
 * <p>
 * Title: {@link BCcSchedulerFactoryBean}
 * </p>
 * <p>
 * Description: Scheduler Factory Bean
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 27.6.2013 22:11:57
 * @version $Rev: 24 $
 */
public class BCcSchedulerFactoryBean extends SchedulerFactoryBean {

	@Override
	public void destroy() throws SchedulerException {
		super.destroy();

		logger.info("Quartz Scheduler: waiting for the threads");
		try {
			Thread.sleep(1000);
		}
		catch (InterruptedException ex) {
			logger.warn("Interrupted", ex);
			Thread.currentThread().interrupt();
		}

		long currentTimeMillis = System.currentTimeMillis();
		while (isRunning()) {
			logger.info("Quartz Scheduler: It is still running, waiting for stopping");

			try {
				Thread.sleep(1000);
			}
			catch (InterruptedException ex) {
				logger.warn("Interrupted", ex);
				Thread.currentThread().interrupt();
			}

			if (currentTimeMillis > BCsDateTimeUtils.MILLISECONDS_PER_SECOND * 60) {
				logger.warn("Quartz Scheduler: It was not stopped properly - forced interrupted!");
			}
		}

		logger.info("Quartz Scheduler: the scheduler factory has been destroyed!");
	}

}
