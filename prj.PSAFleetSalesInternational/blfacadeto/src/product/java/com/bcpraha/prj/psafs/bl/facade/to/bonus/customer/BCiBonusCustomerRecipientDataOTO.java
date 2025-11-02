package com.bcpraha.prj.psafs.bl.facade.to.bonus.customer;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusTripartiteSalesInclusionType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiBonusCustomerRecipientDataOTO}
 * </p>
 * <p>
 * Description: Bonus Customer Recipient Data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 29.07.2021 14:34
 */
@PlTO
@BlTO
public interface BCiBonusCustomerRecipientDataOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * Gets bonus id.
	 *
	 * @return the bonus id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DBO_BONUS_ENTITY.BONUS_ID_NULLABLE)
	BCcDataId getBonusId();

	/**
	 * @return bonus customer list
	 */
	@Valid
	@Nullable(value = false)
	List<BCiBonusCustomerItemOTO> getBonusCustomerList();

	/**
	 * @return bonus protocol list
	 */
	@Valid
	@Nullable(value = false)
	List<BCiBonusProtocolItemOTO> getBonusProtocolList();

	/**
	 * @return bonus tripartite sales inclusion type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DBO_BONUS_ENTITY.TRIPARTITE_SALES_INCLUSION_TYPE_NULLABLE)
	BCnBonusTripartiteSalesInclusionType getTripartiteSalesInclusionType();

	/* Field permission */

	/**
	 * Indicates whether "tripartite sales inclusion type" field can be modified or not
	 *
	 * @return permission level for "tripartite sales inclusion type" field modification
	 */
	BCnPermissionLevel getTripartiteSalesInclusionTypeFieldPermissionLevel();

	/* Security actions */

	/**
	 * Indicates whether "bonus customer recipient data" can be modified or not
	 *
	 * @return permission level for the "bonus customer recipient data" modification
	 */
	BCnPermissionLevel getBonusCustomerRecipientDataModificationPermissionLevel();

	/**
	 * Indicates whether "bonus customer" can be added or not
	 *
	 * @return permission level for the "bonus customer" adding
	 */
	BCnPermissionLevel getBonusCustomerAddingPermissionLevel();

	/**
	 * Indicates whether "bonus protocol" can be added or not
	 *
	 * @return permission level for the "bonus protocol" adding
	 */
	BCnPermissionLevel getBonusProtocolAddingPermissionLevel();
}
