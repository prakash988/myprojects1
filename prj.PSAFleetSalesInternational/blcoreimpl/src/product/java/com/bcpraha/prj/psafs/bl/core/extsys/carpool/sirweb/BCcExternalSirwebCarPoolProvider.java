package com.bcpraha.prj.psafs.bl.core.extsys.carpool.sirweb;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.lib.customer.psa.ws.sirweb.customer.BCiSirwebClientBusinessFacade;
import com.bcpraha.lib.customer.psa.ws.sirweb.customer.BCiSirwebCustomerCarPoolItemOTO;
import com.bcpraha.lib.customer.psa.ws.sirweb.customer.BCiSirwebCustomerDetailOTO;
import com.bcpraha.lib.customer.psa.ws.sirweb.customer.BCiSirwebCustomerItemOTO;
import com.bcpraha.lib.customer.psa.ws.sirweb.customer.BCnSirwebCarUtilizationType;
import com.bcpraha.lib.customer.psa.ws.sirweb.customer.BCnSirwebCustomerValidityType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarUtilizationType;
import com.bcpraha.prj.psafs.bl.core.extsys.carpool.BCcExternalCarPoolData;
import com.bcpraha.prj.psafs.bl.core.extsys.carpool.BCcExternalCommonCarPoolProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.carpool.BCiExternalCarPoolData;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBrandEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarBrandEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;

/**
 * <p>
 * Title: {@link BCcExternalSirwebCarPoolProvider}
 * </p>
 * <p>
 * Description: External FR Car Pool Provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.09.2023 15:04
 */
@Service
public class BCcExternalSirwebCarPoolProvider extends BCcExternalCommonCarPoolProvider {

	@Autowired
	private BCiSirwebClientBusinessFacade sirwebBusinessFacade;

	@Override
	public String getExternalServiceCode() {
		return "SIRWEB";
	}

	@Override
	public String getExternalServiceName() {
		return "SIRWEB";
	}

	@Override
	public BCiExternalCarPoolResult resolveCarPoolData(
			BCcDataId aExternalSystemId,
			BCcCustomerEO aCustomerEO) {

		BCiSirwebCustomerDetailOTO customerDetailOTO = null;
		Throwable exception = null;
		try {
			customerDetailOTO = resolveCustomerDetail(aCustomerEO);
		}
		catch (Throwable aException) {
			exception = aException;
		}

		if (exception != null || customerDetailOTO == null) {
			return createExternalCarPoolResult(exception);
		}

		List<BCiExternalCarPoolData> externalCarPoolData = new ArrayList<>();

		Map<BCcDataId, BCiExternalCarPoolData> otherCarBrandsExternalCarPoolDataMap = new HashMap<>();

		customerDetailOTO.getCarPoolItemList().stream()
				.map((BCiSirwebCustomerCarPoolItemOTO aExternalCarPoolData) -> resolveExternalCarPoolData(
						aExternalSystemId,
						aCustomerEO.getMarketId(),
						aExternalCarPoolData))
				.forEach(e -> {
							if (e.isOtherCarBrands()) {
								otherCarBrandsExternalCarPoolDataMap.merge(
										e.getCarSegmentId(),
										e,
										(a, b) -> new BCcExternalCarPoolData(
												a.getCarSegmentId(),
												a.getCarBrandId(),
												a.getCarBrandName(),
												a.isOtherCarBrands(),
												a.getCarCount() + b.getCarCount()));
							}
							else {
								externalCarPoolData.add(e);
							}
						}
				);

		externalCarPoolData.addAll(otherCarBrandsExternalCarPoolDataMap.values());

		return createExternalCarPoolResult(externalCarPoolData);
	}

	private BCiSirwebCustomerDetailOTO resolveCustomerDetail(BCcCustomerEO aCustomerEO) {
		List<BCiSirwebCustomerItemOTO> sirwebCustomerItemList = sirwebBusinessFacade.getCustomerList(
				aCustomerEO.getCustomerNationalIdent(),
				100);

		if (sirwebCustomerItemList.isEmpty()) {
			throw new IllegalStateException(
					"No customer found for the national ident [" + aCustomerEO.getCustomerNationalIdent() + "] by the SirWeb API");
		}

		BCiSirwebCustomerItemOTO sirwebCustomerItemOTO = findSirwebCustomerItem(sirwebCustomerItemList);
		String sirWebCustomerId = sirwebCustomerItemOTO.getSirWebCustomerId();

		BCiSirwebCustomerDetailOTO customerDetailOTO = sirwebBusinessFacade.getCustomerDetail(sirWebCustomerId);
		return customerDetailOTO;
	}

	private BCiSirwebCustomerItemOTO findSirwebCustomerItem(List<BCiSirwebCustomerItemOTO> aSirwebCustomerItemList) {

		BCiSirwebCustomerItemOTO activeCustomerItemOTO = aSirwebCustomerItemList.stream()
				.filter(e -> BCnSirwebCustomerValidityType.DIFFUSIBLE_ACTIVE.equals(e.getValidityType()))
				.filter(e -> BCsObjectUtils.objectsEqual("1", e.getSiege()))
				.findFirst()
				.orElse(null);
		if (activeCustomerItemOTO != null) {
			return activeCustomerItemOTO;
		}

		return aSirwebCustomerItemList.stream()
				.min(Comparator.comparing(BCiSirwebCustomerItemOTO::getValidityType))
				.orElseThrow(() -> new IllegalStateException("SIRWEB customer list is empty!"));
	}

	private BCiExternalCarPoolData resolveExternalCarPoolData(
			BCcDataId aExternalSystemId, BCcDataId aMarketId,
			BCiSirwebCustomerCarPoolItemOTO aCustomerCarPoolItemOTO) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCnCarUtilizationType carUtilizationType = resolveCarUtilizationType(aCustomerCarPoolItemOTO.getCarUtilizationType());
		BCcCarSegmentEO carSegmentEO = carDAO.findEstimatedCarSegment(carUtilizationType);
		if (carSegmentEO == null) {
			throw new IllegalStateException("Car Segment EO not found for car utilization type [" + carUtilizationType + "]");
		}

		BCcCarBrandEO carBrandEO = null;
		if (aCustomerCarPoolItemOTO.getCarBrandCode() != null) {
			carBrandEO = carDAO.findCarBrand(aCustomerCarPoolItemOTO.getCarBrandCode());
			BCcExternalCarBrandEO externalCarBrandEO = carDAO.findExternalCarBrand(
					aExternalSystemId,
					aMarketId,
					aCustomerCarPoolItemOTO.getCarBrandCode());
			if (externalCarBrandEO != null) {
				carBrandEO = externalCarBrandEO.getCarBrand();
			}
		}

		return new BCcExternalCarPoolData(
				carSegmentEO.getCarSegmentId(),
				carBrandEO != null ? carBrandEO.getCarBrandId() : null,
				carBrandEO != null ? carBrandEO.getCarBrandName() : null,
				aCustomerCarPoolItemOTO.isOtherCarBrands() || carBrandEO == null,
				aCustomerCarPoolItemOTO.getCarCount());
	}

	private BCnCarUtilizationType resolveCarUtilizationType(BCnSirwebCarUtilizationType aCarUtilizationType) {
		switch (aCarUtilizationType) {
		case PASSENGER_CAR:
			return BCnCarUtilizationType.PASSENGER_CAR;
		case COMMERCIAL_CAR:
			return BCnCarUtilizationType.COMMERCIAL_CAR;
		default:
			throw new IllegalStateException("Unexpected value: " + aCarUtilizationType);
		}
	}

}
