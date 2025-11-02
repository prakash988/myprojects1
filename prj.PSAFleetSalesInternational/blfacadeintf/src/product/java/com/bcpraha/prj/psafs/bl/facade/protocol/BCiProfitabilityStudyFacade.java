package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCiProfitabilityStudyAutomaticCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCiProfitabilityStudyManualCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCiProfitabilityStudyMessageItemOTO;

/**
 * <p>
 * Title: {@link BCiProfitabilityStudyFacade}
 * </p>
 * <p>
 * Description: Profitability study facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.06.2021 10:44
 */
@Validated
public interface BCiProfitabilityStudyFacade {

	/**
	 * Creates profitability study
	 *
	 * @param aProtocolId the protocol identifier
	 * @param aProtocolRequestId the protocol request identifier
	 * @return external url
	 */
	String createProfitabilityStudy(@NotNull BCcDataId aProtocolId, BCcDataId aProtocolRequestId);

	/**
	 * Creates profitability study
	 *
	 * @param aProtocolId the protocol identifier
	 * @param aProtocolRequestId the protocol request identifier
	 * @param aForceCreation force creation
	 * @return result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProfitabilityStudyManualCreationResultOTO createManualProfitabilityStudy(
			@NotNull BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			boolean aForceCreation);

	/**
	 * Creates profitability study
	 *
	 * @param aProtocolId the protocol identifier
	 * @param aProtocolRequestId the protocol request identifier
	 * @param aForceCreation force creation
	 * @return result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProfitabilityStudyAutomaticCreationResultOTO createAutomaticProfitabilityStudy(
			@NotNull BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			boolean aForceCreation);

	/**
	 * @param aProfitabilityStudyId the profitability study identifier
	 * @param aChangeTimestamp change timestamp
	 */
	void scheduleProfitabilityStudyDataUpdate(@NotNull BCcDataId aProfitabilityStudyId, @NotNull Long aChangeTimestamp);

	/**
	 * @param aProfitabilityStudyId the profitability study identifier
	 * @return message list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiProfitabilityStudyMessageItemOTO> getProfitabilityStudyMessageList(@NotNull BCcDataId aProfitabilityStudyId);

}
