package com.bcpraha.prj.psafs.bl.facade.protocol.request.workflow;

import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.testng.Assert;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolRequestFacade;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCcgdProtocolBenefitITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolBenefitITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolBenefitOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolPromoCodeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCcgdProtocolRequestProtocolITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestProtocolDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestProtocolITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestProtocolITO;

/**
 * <p>
 * Title: {@link BCcProtocolRequestProtocolDataModificationCommand}
 * </p>
 * <p>
 * Description: Protocol request protocol data modification workflow command implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 12/1/2020 4:31 PM
 */
public abstract class BCcProtocolRequestProtocolDataModificationCommand extends BCcWorkflowStepCommand<BCcDataId, BCcDataId> {

	/**
	 * Constructs {@link BCcProtocolRequestProtocolDataModificationCommand}
	 */
	public BCcProtocolRequestProtocolDataModificationCommand() {
	}

	@Override
	public BCcDataId execute(BCcDataId aProtocolRequestId) {

		BCiProtocolRequestFacade protocolRequestFacade = BCsProtocolRequestWorkflowHelper.getProtocolRequestFacade();

		BCiProtocolRequestProtocolDataOTO protocolRequestProtocolDataOTO = protocolRequestFacade.getProtocolRequestProtocolData(
				aProtocolRequestId);
		Assert.assertNotNull(protocolRequestProtocolDataOTO);

		BCiProtocolRequestProtocolITO protocolRequestProtocolITO = modifyRequestProtocolData(protocolRequestProtocolDataOTO);
		protocolRequestFacade.modifyProtocolRequestProtocolData(protocolRequestProtocolITO);

		BCiProtocolRequestProtocolDataOTO updatedProtocolRequestProtocolData = protocolRequestFacade.getProtocolRequestProtocolData(
				aProtocolRequestId);

		Assert.assertEquals(
				updatedProtocolRequestProtocolData.getValidSince(),
				BCsCommonUtils.normalizeValidSince(protocolRequestProtocolITO.getValidSince()));
		Assert.assertEquals(
				updatedProtocolRequestProtocolData.getValidUntil(),
				BCsCommonUtils.normalizeValidUntil(protocolRequestProtocolITO.getValidUntil()));
		Assert.assertEquals(
				updatedProtocolRequestProtocolData.getProtocolBenefitList().size(),
				protocolRequestProtocolITO.getProtocolBenefitList().size());
		Assert.assertEquals(
				updatedProtocolRequestProtocolData.getPromoCodeList().size(),
				protocolRequestProtocolITO.getPromoCodeIdList().size());

		return protocolRequestProtocolDataOTO.getProtocolRequestId();
	}

	private BCiProtocolRequestProtocolITO modifyRequestProtocolData(BCiProtocolRequestProtocolDataOTO aProtocolRequestProtocolDataOTO) {

		Date validSince = modifyValidSince(aProtocolRequestProtocolDataOTO.getValidSince());
		Date validUntil = modifyValidUntil(aProtocolRequestProtocolDataOTO.getValidUntil());

		List<BCcDataId> promoCodeIdList = resolvePromoCodeIdList(
				aProtocolRequestProtocolDataOTO.getProtocolRequestId(),
				aProtocolRequestProtocolDataOTO.getPromoCodeList());

		List<BCiProtocolBenefitITO> benefitList = resolveBenefitList(
				aProtocolRequestProtocolDataOTO.getProtocolRequestId(),
				aProtocolRequestProtocolDataOTO.getProtocolBenefitList());

		BCigdProtocolRequestProtocolITO protocolRequestProtocolITO = new BCcgdProtocolRequestProtocolITO();
		protocolRequestProtocolITO.setProtocolRequestId(aProtocolRequestProtocolDataOTO.getProtocolRequestId());
		protocolRequestProtocolITO.setChangeTimestamp(aProtocolRequestProtocolDataOTO.getChangeTimestamp());
		protocolRequestProtocolITO.setValidSince(validSince);
		protocolRequestProtocolITO.setValidUntil(validUntil);
		protocolRequestProtocolITO.setPromoCodeIdList(promoCodeIdList);
		protocolRequestProtocolITO.setComment(aProtocolRequestProtocolDataOTO.getComment());
		protocolRequestProtocolITO.setProtocolBenefitList(benefitList);

		return protocolRequestProtocolITO;
	}

	private List<BCcDataId> resolvePromoCodeIdList(BCcDataId aProtocolRequestId, List<BCiProtocolPromoCodeOTO> aPromoCodeList) {
		BCiProtocolRequestFacade protocolRequestFacade = BCsProtocolRequestWorkflowHelper.getProtocolRequestFacade();
		List<BCiProtocolPromoCodeOTO> availablePromoCodeList = protocolRequestFacade.getAvailablePromoCodeList(aProtocolRequestId);

		List<BCcDataId> promoCodeIdList = aPromoCodeList.stream().map(BCiKeyValueOTO::getId).collect(Collectors.toList());
		List<BCcDataId> availablePromoCodeIdList = availablePromoCodeList.stream().map(BCiKeyValueOTO::getId).collect(Collectors.toList());

		Collection<BCcDataId> promoCodeCollection = modifyPromoCodes(promoCodeIdList, availablePromoCodeIdList);
		return promoCodeCollection.stream().distinct().collect(Collectors.toList());
	}

	private List<BCiProtocolBenefitITO> resolveBenefitList(
			BCcDataId aProtocolRequestId,
			List<BCiProtocolBenefitOTO> aProtocolBenefitList) {
		BCiProtocolRequestFacade protocolRequestFacade = BCsProtocolRequestWorkflowHelper.getProtocolRequestFacade();
		List<BCiProtocolBenefitOTO> availableProtocolBenefitList = protocolRequestFacade.getAvailableProtocolBenefitList(aProtocolRequestId);

		Collection<BCiProtocolBenefitOTO> benefitCollection = modifyBenefits(aProtocolBenefitList, availableProtocolBenefitList);
		List<BCiProtocolBenefitITO> benefitList = benefitCollection.stream().map(e -> {
			BCcgdProtocolBenefitITO protocolBenefitITO = new BCcgdProtocolBenefitITO();
			protocolBenefitITO.setBenefitId(e.getBenefitId());
			protocolBenefitITO.setBenefitName(e.getBenefitId() == null ? e.getBenefitName() : null);
			protocolBenefitITO.setDescription(e.getDescription());
			return protocolBenefitITO;
		}).collect(Collectors.toList());

		return benefitList;
	}

	/**
	 * @param aPromoCodeIdList promo code id list
	 * @param aAvailablePromoCodeIdList available promo code id list
	 * @return promo codes
	 */
	public Collection<BCcDataId> modifyPromoCodes(List<BCcDataId> aPromoCodeIdList, List<BCcDataId> aAvailablePromoCodeIdList) {
		return aPromoCodeIdList;
	}

	/**
	 * @param aProtocolBenefitList modify benefits
	 * @param aAvailableProtocolBenefitList available benefits
	 * @return benefit list
	 */
	public Collection<BCiProtocolBenefitOTO> modifyBenefits(
			List<BCiProtocolBenefitOTO> aProtocolBenefitList,
			List<BCiProtocolBenefitOTO> aAvailableProtocolBenefitList) {
		return aProtocolBenefitList;
	}

	/**
	 * @param aValidSince valid since
	 * @return modified valid since
	 */
	public Date modifyValidSince(Date aValidSince) {
		return aValidSince;
	}

	/**
	 * @param aValidUntil valid until
	 * @return modified valid until
	 */
	public Date modifyValidUntil(Date aValidUntil) {
		return aValidUntil;
	}
}
