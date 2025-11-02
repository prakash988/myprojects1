package com.bcpraha.prj.hdsm.bl.facade.reportarchiv;

/**
 * <p>
 * Title: {@link BCcReportArchivBenutzerTestParameter}
 * </p>
 * <p>
 * Description: Report Archiv Benutzer Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 7/29/2019 10:09 AM
 */
public class BCcReportArchivBenutzerTestParameter implements BCiReportArchivBenutzerTestParameter {

	private final Long idHaendler;

	/**
	 * Report archiv benutzer test parameter
	 *
	 * @param aIdHaendler id haendler
	 */
	public BCcReportArchivBenutzerTestParameter( Long aIdHaendler) {
		idHaendler = aIdHaendler;
	}

	@Override
	public Long getIdHaendler() {
		return idHaendler;
	}
}
