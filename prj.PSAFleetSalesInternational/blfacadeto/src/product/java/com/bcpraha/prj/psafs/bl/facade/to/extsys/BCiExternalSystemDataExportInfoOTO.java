package com.bcpraha.prj.psafs.bl.facade.to.extsys;

import java.util.Date;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;

/**
 * <p>
 * Title: {@link BCiExternalSystemDataExportInfoOTO}
 * </p>
 * <p>
 * Description: External system data export statics item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.06.2022 9:48
 */
@PlTO
public interface BCiExternalSystemDataExportInfoOTO extends BCiOutputDataObject {

	/**
	 * @return mandant key value OTO
	 */
	@Valid
	BCiMandantKeyValueOTO getMandant();

	/**
	 * @return export performed at
	 */
	Date getFirstExportPerformedAt();

	/**
	 * @return last export performed at
	 */
	Date getLastExportPerformedAt();

	/**
	 * @return is export needed
	 */
	boolean isExportRequired();

}
