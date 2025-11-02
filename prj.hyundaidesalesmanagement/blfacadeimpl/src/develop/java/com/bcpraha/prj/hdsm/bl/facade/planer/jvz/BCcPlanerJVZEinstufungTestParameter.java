package com.bcpraha.prj.hdsm.bl.facade.planer.jvz;

/**
 * <p>
 * Title: {@link BCcPlanerJVZEinstufungTestParameter}
 * </p>
 * <p>
 * Description: JVZ einstufung test parameter for LW-Planer
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 2/22/2019 11:11 AM
 */
public class BCcPlanerJVZEinstufungTestParameter implements BCiPlanerJVZEinstufungTestParameter {

	private final Integer jahr;
	private final Integer jvzEinstufungLw;
	private final Integer jvzEinstufungVfw;
	private final Integer jvzEinstufungVb;
	private final String begruendung;
	private final int jvzHistoryCountBeforeUpdate;
	private final int jvzHistoryCountAfterUpdate;

	/**
	 * Constructor {@link BCcPlanerJVZEinstufungTestParameter}
	 * @param aJahr jahr
	 * @param aJvzEinstufungLw JVZ einstufung LW
	 * @param aJvzEinstufungVfw JVZ einstufung VFW
	 * @param aJvzEinstufungVb JVZ einstufung VB
	 * @param aBegruendung begruendung
	 * @param aJvzHistoryCountBeforeUpdate jvz history before update
	 * @param aJvzHistoryCountAfterUpdate jvz count after update
	 */
	public BCcPlanerJVZEinstufungTestParameter(
			Integer aJahr,
			Integer aJvzEinstufungLw,
			Integer aJvzEinstufungVfw,
			Integer aJvzEinstufungVb,
			String aBegruendung,
			int aJvzHistoryCountBeforeUpdate,
			int aJvzHistoryCountAfterUpdate) {
		this.jahr = aJahr;
		this.jvzEinstufungLw = aJvzEinstufungLw;
		jvzEinstufungVfw = aJvzEinstufungVfw;
		jvzEinstufungVb = aJvzEinstufungVb;
		this.begruendung = aBegruendung;
		this.jvzHistoryCountBeforeUpdate = aJvzHistoryCountBeforeUpdate;
		this.jvzHistoryCountAfterUpdate = aJvzHistoryCountAfterUpdate;
	}

	@Override
	public Integer getJahr() {
		return jahr;
	}

	@Override
	public Integer getJvzEinstufungLw() {
		return jvzEinstufungLw;
	}

	@Override
	public Integer getJvzEinstufungVfw() {
		return jvzEinstufungVfw;
	}

	@Override
	public Integer getJvzEinstufungVb() {
		return jvzEinstufungVb;
	}

	@Override
	public String getBegruendung() {
		return begruendung;
	}

	@Override
	public int getExpectedJVZEinstufungHistoryCountBeforeInsert() {
		return jvzHistoryCountBeforeUpdate;
	}

	@Override
	public int getExpectedJVZEinstufungHistoryCountAfterInsert() {
		return jvzHistoryCountAfterUpdate;
	}
}