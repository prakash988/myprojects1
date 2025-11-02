package com.bcpraha.prj.psafs.bl.facade.to.bonus.report;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiBonusReportInfoItemOTO}
 * </p>
 * <p>
 * Description: Bonus report info item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 28.05.2021 15:39
 */
@PlTO
public interface BCiBonusReportInfoItemOTO extends BCiOutputDataObject {

	/**
	 * @return bonus id
	 */
	BCcDataId getBonusId();

	/**
	 * @return is selected
	 */
	boolean isSelected();

	/**
	 * @return mandant
	 */
	BCnMandant getMandant();

	/**
	 * @return bonus code
	 */
	String getBonusCode();

	/**
	 * @return bonus state
	 */
	BCnBonusState getBonusState();

	/**
	 * @return state color
	 */
	BCnBonusReportBonusStateColor getBonusStateColor();

	/**
	 * @return valid since
	 */
	Date getValidSince();

	/**
	 * @return valid until
	 */
	Date getValidUntil();

	/**
	 * @return bonus report state
	 */
	BCnBonusReportState getBonusReportState();

}
