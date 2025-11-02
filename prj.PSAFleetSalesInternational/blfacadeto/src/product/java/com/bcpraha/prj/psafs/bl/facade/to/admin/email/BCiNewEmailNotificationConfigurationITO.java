package com.bcpraha.prj.psafs.bl.facade.to.admin.email;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiNewEmailNotificationConfigurationITO}
 * </p>
 * <p>
 * Description: new email notification configuration ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.06.2023 15:27
 */
@PlTO
public interface BCiNewEmailNotificationConfigurationITO extends BCiEmailNotificationConfigurationITO{

	/**
	 * @return market id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_EMAIL_NOTIFICATION_CONFIGURATION_ENTITY.MARKET_ID_NULLABLE)
	BCcDataId getMarketId();
}
