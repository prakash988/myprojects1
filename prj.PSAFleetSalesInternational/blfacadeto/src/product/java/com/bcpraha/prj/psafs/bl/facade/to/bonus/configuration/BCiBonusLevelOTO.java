package com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>Title: {@link BCiBonusLevelOTO}</p>
 * <p>Description: The bonus level OTO</p>
 * <p>Copyright: Copyright (c) 2021 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 04.08.2021 15:48:07
 */
@PlTO
public interface BCiBonusLevelOTO extends BCiBonusLevelTO, BCiOutputDataObject {

	/**
	 * @return the identifier of the bonus level
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DBO_BONUS_LEVEL_ENTITY.BONUS_LEVEL_ID_NULLABLE)
	BCcDataId getBonusLevelId();

	/**
	 * @return the name of the bonus level (e.g. L1, L2, ...)
	 */
	@NotNull
	String getBonusLevelName();

}
