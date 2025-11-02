package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalUserGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.user.BCiFinancialApprovalUserBrowseViewOTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalUserFacade}
 * </p>
 * <p>
 * Description: Financial approval user facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 23.08.2022 21:00
 */
@Validated
public interface BCiFinancialApprovalUserFacade {

	/**
	 * Gets browse view for the financial approval user
	 *
	 * @param aDataFilter Data filter
	 * @return browse view for the financial approval user
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiFinancialApprovalUserBrowseViewOTO getFinancialApprovalUserBrowseView(@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify financial approval user grid configuration according to given view type.
	 *
	 * @param aViewType financial approval user view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyFinancialApprovalUserGridConfiguration(
			@NotNull BCnFinancialApprovalUserGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getFinancialApprovalUserBrowseExportAsyncProcess(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @return available market name list for filter
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameList();

	/**
	 * @return available user role list for filter
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCnUserRole> getAvailableFilterUserRoleList();

}
