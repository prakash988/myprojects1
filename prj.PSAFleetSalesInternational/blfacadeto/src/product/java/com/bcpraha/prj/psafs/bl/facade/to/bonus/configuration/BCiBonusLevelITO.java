package com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiBonusLevelITO}
 * </p>
 * <p>
 * Description: The bonus level ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 04.08.2021 15:50:07
 */
@PlTO
public interface BCiBonusLevelITO extends BCiBonusLevelTO, BCiInputDataObject {

	/**
	 * @return the identifier of the bonus level (can be <code>null</code> in case of new records)
	 */
	BCcDataId getBonusLevelId();

}
