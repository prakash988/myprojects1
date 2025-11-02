package com.bcpraha.prj.hdsm.bl.core.extsys.common;

import com.bcpraha.common.util.async.BCcProcessTask;

/**
 * <p>
 * Title: {@link BCcProgressHolder}
 * </p>
 * <p>
 * Description: Progress holder implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date Apr 29, 2014 3:12:14 PM
 */
public class BCcProgressHolder implements BCiProgressHolder {

	private static final double SMOOTHING_FACTOR = 0.01;
	private static final double DIFFERENCE_FACTOR = 0.5;

	private final BCcProcessTask<Long> processTask;
	private final long total;
	private long offset = 0;
	private Long time = null;
	private double lastEstimation = 0;

	/**
	 * Constructs {@link BCcProgressHolder}
	 *
	 * @param aProcessTask process task
	 * @param aTotal total
	 */
	public BCcProgressHolder(BCcProcessTask<Long> aProcessTask, long aTotal) {
		processTask = aProcessTask;
		total = aTotal;
	}

	/**
	 * Constructs {@link BCcProgressHolder}
	 *
	 * @param aProcessTask process task
	 * @param aTotal total
	 * @param aOffset offset
	 */
	public BCcProgressHolder(BCcProcessTask<Long> aProcessTask, long aTotal, long aOffset) {
		processTask = aProcessTask;
		total = aTotal;
		offset = aOffset;
	}

	@Override
	public void update() {

		if (processTask == null) {
			return;
		}

		processTask.setProgress((int) ((offset / (double) total) * 100));

		double elapsed = processTask.getElapsedTime();
		double est1 = elapsed / (offset == 0 ? 1 : offset);

		double est2 = est1;
		int weightFactor = 2;
		if (time == null) {
			time = System.currentTimeMillis();
		}
		else {
			Long currentTime = System.currentTimeMillis();
			est2 = (currentTime - time) / 1000;
			time = currentTime;

			double differenceCoef = est2 / est1;
			differenceCoef = (differenceCoef < 1 ? 1 / differenceCoef : differenceCoef) - 1;
			weightFactor = (int) Math.abs(differenceCoef / DIFFERENCE_FACTOR) + 1;
		}

		double currentEstimation = (weightFactor * est1 + est2) / (weightFactor + 1);
		lastEstimation = SMOOTHING_FACTOR * lastEstimation + (1 - SMOOTHING_FACTOR) * currentEstimation;

		processTask.setEstimatedTime((long) (lastEstimation * (total - offset)));

		if (offset < total) {
			offset++;
		}
	}
}
