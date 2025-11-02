package com.bcpraha.prj.psafs.bl.facade.to.customer.selection;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerSelectionMemberItemOTO;

/**
 * <p>
 * Title: {@link BCiCustomerSelectionMemberBrowseViewOTO}
 * </p>
 * <p>
 * Description: Customer selection member browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 62 $
 * @date 13.8.2014 22:16:34
 */
@PlTO
public interface BCiCustomerSelectionMemberBrowseViewOTO extends BCiBaseDataListOTO<BCiCustomerSelectionMemberItemOTO> {


	/* Action securities */

	/**
	 * Indicates whether a single customer/customer person can be added or not
	 *
	 * @return permission level for adding of a single customer person
	 */
	BCnPermissionLevel getAddMemberPermissionLevel();

	/**
	 * Indicates whether new members can be added or not
	 *
	 * @return permission level for adding of new members
	 */
	BCnPermissionLevel getAddMembersPermissionLevel();

	/**
	 * Indicates whether an existing member can be removed or not
	 *
	 * @return permission level for removing of the member
	 */
	BCnPermissionLevel getRemoveMemberPermissionLevel();

	/**
	 * Indicates whether existing members can be removed or not
	 *
	 * @return permission level for removing of the members
	 */
	BCnPermissionLevel getRemoveMembersPermissionLevel();

	/**
	 * Indicates whether all members can be removed or not
	 *
	 * @return permission level for removing of all members
	 */
	BCnPermissionLevel getRemoveAllMembersPermissionLevel();

	/**
	 * @return the permission level for the customer selection list exporting
	 */
	BCnPermissionLevel getCustomerSelectionMemberListExportPermissionLevel();

}
