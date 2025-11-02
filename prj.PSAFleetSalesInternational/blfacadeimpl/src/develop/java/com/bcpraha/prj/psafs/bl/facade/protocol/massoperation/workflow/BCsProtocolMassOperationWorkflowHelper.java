package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.workflow;

import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolMassOperationFacade;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassModificationAddLeasersDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassModificationProtocolUpdateDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassModificationProtocolValidityUpdateDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassOperationITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationAddLeasersDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationAddLeasersDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationProtocolUpdateDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationProtocolUpdateDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationProtocolValidityUpdateDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationProtocolValidityUpdateDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdProtocolMassModificationAddLeasersDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdProtocolMassModificationProtocolUpdateDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdProtocolMassModificationProtocolValidityUpdateDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdProtocolMassOperationITO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;

/**
 * <p>
 * Title: {@link BCsProtocolMassOperationWorkflowHelper}
 * </p>
 * <p>
 * Description: Protocol mass operation workflow helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 12.06.2024 10:42
 */
@Component
public final class BCsProtocolMassOperationWorkflowHelper {

	private static BCiProtocolMassOperationFacade protocolMassOperationFacade;
	private static BCiDaoManager daoManager;

	private BCsProtocolMassOperationWorkflowHelper() {
	}

	/**
	 * @return the protocolMassOperationFacade
	 */
	public static BCiProtocolMassOperationFacade getProtocolMassOperationFacade() {
		return protocolMassOperationFacade;
	}

	/**
	 * @param aProtocolMassOperationFacade the protocolMassOperationFacade
	 */
	@Autowired
	public void setProtocolMassOperationFacade(BCiProtocolMassOperationFacade aProtocolMassOperationFacade) {
		protocolMassOperationFacade = aProtocolMassOperationFacade;
	}

	/**
	 * @return the daoManager
	 */
	public static BCiDaoManager getDaoManager() {
		return daoManager;
	}

	/**
	 * @param aDaoManager the daoManager
	 */
	@Autowired
	public void setDaoManager(BCiDaoManager aDaoManager) {
		daoManager = aDaoManager;
	}

	/**
	 * Converts BCiProtocolMassModificationITO from BCiProtocolMassModificationDetailOTO
	 * @param aOto BCiProtocolMassModificationDetailOTO
	 * @return BCiProtocolMassModificationITO
	 */
	public static BCiProtocolMassOperationITO convertToITO(BCiProtocolMassOperationDetailOTO aOto) {
		if (aOto == null) return null;

		BCigdProtocolMassOperationITO ito = new BCcgdProtocolMassOperationITO();

		//fill data
		ito.setProtocolMassOperationId(aOto.getProtocolMassOperationId());
		ito.setOperationName(aOto.getOperationName());
		ito.setAddLeasersData(convertToITO(aOto.getAddLeasersData()));
		ito.setChangeTimestamp(aOto.getChangeTimestamp());
		ito.setProtocolUpdateData(convertToITO(aOto.getProtocolUpdateData()));
		ito.setProtocolValidityUpdateData(convertToITO(aOto.getProtocolValidityUpdateData()));

		return ito;
	}

	/**
	 * Converts BCiProtocolMassModificationAddLeasersDataOTO to BCiProtocolMassModificationAddLeasersDataITO
	 * @param aOto BCiProtocolMassModificationAddLeasersDataOTO
	 * @return BCiProtocolMassModificationAddLeasersDataITO
	 */
	public static BCiProtocolMassModificationAddLeasersDataITO convertToITO(BCiProtocolMassModificationAddLeasersDataOTO aOto){
		if (aOto == null) return null;

		BCigdProtocolMassModificationAddLeasersDataITO ito = new BCcgdProtocolMassModificationAddLeasersDataITO();

		//fill data
		ito.setLeaserIdList(aOto.getLeaserList() == null ? null : aOto.getLeaserList().stream().map(BCiKeyValueOTO::getId).collect(Collectors.toList()));
		ito.setValidSince(aOto.getMinimalValidSince() == null ? aOto.getValidSince() : aOto.getMinimalValidSince());
		ito.setValidUntil(aOto.getMaximalValidUntil() == null ? aOto.getValidUntil() : aOto.getMaximalValidUntil());

		return ito;
	}

	/**
	 * Converts BCiProtocolMassModificationProtocolUpdateDataOTO to BCiProtocolMassModificationProtocolUpdateDataITO
	 * @param aOto BCiProtocolMassModificationProtocolUpdateDataOTO
	 * @return BCiProtocolMassModificationProtocolUpdateDataITO
	 */
	public static  BCiProtocolMassModificationProtocolUpdateDataITO convertToITO(BCiProtocolMassModificationProtocolUpdateDataOTO aOto){
		if (aOto == null) return null;

		BCigdProtocolMassModificationProtocolUpdateDataITO ito = new BCcgdProtocolMassModificationProtocolUpdateDataITO();

		//fill data
		ito.setValidSince(aOto.getMinimalValidSince() == null ? aOto.getValidSince() : aOto.getMinimalValidSince());

		return ito;
	}

	/**
	 * Converts BCiProtocolMassModificationProtocolValidityUpdateDataOTO to BCiProtocolMassModificationProtocolValidityUpdateDataITO
	 * @param aOto BCiProtocolMassModificationProtocolValidityUpdateDataOTO
	 * @return BCiProtocolMassModificationProtocolValidityUpdateDataITO
	 */
	public static BCiProtocolMassModificationProtocolValidityUpdateDataITO convertToITO(BCiProtocolMassModificationProtocolValidityUpdateDataOTO aOto){
		if (aOto == null) return null;

		BCigdProtocolMassModificationProtocolValidityUpdateDataITO ito = new BCcgdProtocolMassModificationProtocolValidityUpdateDataITO();

		//fill data
		ito.setValidUntil(aOto.getMaximalValidUntil() == null ? aOto.getValidUntil() : aOto.getMaximalValidUntil());

		return ito;
	}

}
