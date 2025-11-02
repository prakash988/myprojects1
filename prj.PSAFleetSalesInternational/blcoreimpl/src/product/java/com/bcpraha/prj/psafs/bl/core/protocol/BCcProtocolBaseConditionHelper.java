package com.bcpraha.prj.psafs.bl.core.protocol;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonHelper;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionOptionEO;

/**
 * <p>
 * Title: {@link BCcProtocolBaseConditionHelper}
 * </p>
 * <p>
 * Description: Protocol base condition helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.09.2022 10:38
 */
@Component
public class BCcProtocolBaseConditionHelper extends BCcCommonHelper {

	/**
	 * Updates protocol base condition options
	 *
	 * @param aCarModelIdCollection car model id collections
	 */
	public void updateProtocolBaseConditionOptions(Collection<BCcDataId> aCarModelIdCollection) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		List<BCcProtocolBaseConditionEO> protocolBaseConditionList = protocolDAO.getProtocolBaseConditionList(
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				aCarModelIdCollection,
				false,
				null,
				null,
				null,
				null,
				null);

		protocolBaseConditionList.forEach(this::updateProtocolBaseConditionOptions);
	}

	/**
	 * Updates protocol base condition options
	 *
	 * @param aProtocolBaseConditionEO protocol base condition EO
	 */
	public void updateProtocolBaseConditionOptions(BCcProtocolBaseConditionEO aProtocolBaseConditionEO) {
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		List<BCcExternalCarModelOptionEO> externalCarModelOptionList = carModelDAO.getExternalCarModelOptionList(
				null,
				aProtocolBaseConditionEO.getProtocolBaseConditionId(),
				null);

		Map<BCcExternalCarModelOptionEO, BCcProtocolBaseConditionOptionEO> map = aProtocolBaseConditionEO.getProtocolBaseConditionOptionCollection().stream()
				.collect(Collectors.toMap(BCcProtocolBaseConditionOptionEO::getExternalCarModelOption, e -> e));

		for (BCcExternalCarModelOptionEO externalCarModelOptionEO : externalCarModelOptionList) {

			BCcProtocolBaseConditionOptionEO protocolBaseConditionOptionEO = map.remove(externalCarModelOptionEO);
			if (protocolBaseConditionOptionEO == null) {
				protocolBaseConditionOptionEO = new BCcProtocolBaseConditionOptionEO();
				protocolBaseConditionOptionEO.setProtocolBaseCondition(aProtocolBaseConditionEO);
				protocolBaseConditionOptionEO.setExternalCarModelOption(externalCarModelOptionEO);
				protocolBaseConditionOptionEO.setDiscount(null);
				protocolBaseConditionOptionEO.setDiscountAmount(null);

				protocolDAO.insertProtocolBaseConditionOption(protocolBaseConditionOptionEO);
			}
		}

		for (BCcProtocolBaseConditionOptionEO protocolBaseConditionOptionEO : map.values()) {
			protocolDAO.deleteProtocolBaseConditionOption(protocolBaseConditionOptionEO);
		}
	}

}
