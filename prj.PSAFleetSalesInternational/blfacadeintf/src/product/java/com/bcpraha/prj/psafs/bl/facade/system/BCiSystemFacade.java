package com.bcpraha.prj.psafs.bl.facade.system;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiFinancingTypeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiLanguageKeyValueOTO;

/**
 * <p>
 * Title: {@link BCiSystemFacade}
 * </p>
 * <p>
 * Description: System facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 715 $
 * @date 7.2.2013 16:19:18
 */
@Validated
public interface BCiSystemFacade {

	/**
	 * Cleans temporary files from the database
	 *
	 * @param aTemporaryDataMaxAge Max age in hours when the temporary data are stored in the database
	 */
	void cleanDatabase(int aTemporaryDataMaxAge);

	/**
	 * Cleans old external system logs
	 */
	void cleanHistoryData();

	/**
	 * Finds users according to search pattern. At least three characters has to be entered. The
	 * method tries to find the user according to the first name or last name
	 *
	 * @param aSearchPattern Search pattern
	 * @return List of found users
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> findUsers(String aSearchPattern);

	/**
	 * Change the language of the current logged user
	 *
	 * @param aLanguageId the language id
	 */
	void changeUserLanguage(BCcDataId aLanguageId);

	/**
	 * Gets available language list for current user
	 *
	 * @return available language list
	 */
	@ValidTO
	@NotNull
	@Valid
	List<BCiLanguageKeyValueOTO> getAvailableLanguageList();

	/**
	 * @return list of regions
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getRegionList();

	/**
	 * Gets list of all salutations
	 *
	 * @return list of all salutations
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getSalutationList();

	/**
	 * Gets list of jobs
	 *
	 * @param aOnlyDealerJobs Indicates whether only dealer jobs are returned
	 * @return list of jobs
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getJobList(boolean aOnlyDealerJobs);

	/**
	 * Gets list of financing types
	 *
	 * @return list of financing types
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiFinancingTypeOTO> getFinancingTypeList();

	/**
	 * Confirms that the user has read the system message
	 *
	 * @param aSystemMessageId Identifier of the system message
	 */
	void confirmSystemMessage(@NotNull BCcDataId aSystemMessageId);

	/**
	 * Gets the KAM sales area report
	 *
	 * @param aMarketId market id
	 * @return document ID
	 */
	@NotNull
	BCcDataId getKamSalesAreaReport(BCcDataId aMarketId);

	/**
	 * Get identifier of a generation process.
	 *
	 * @param aMarketId market id
	 * @return process ID
	 */
	@NotNull
	String getKamSalesAreaReportAsyncProcess(BCcDataId aMarketId);

	/**
	 * Update tasks
	 */
	void updateTasks();

}
