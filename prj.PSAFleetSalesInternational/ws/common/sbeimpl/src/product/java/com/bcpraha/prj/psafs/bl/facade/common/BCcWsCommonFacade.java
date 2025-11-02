package com.bcpraha.prj.psafs.bl.facade.common;

import org.apache.commons.lang3.StringUtils;

import com.bcpraha.lib.customer.psa.ws.BCnPsaBrand;
import com.bcpraha.lib.customer.psa.ws.data.BCnStellantisBrand;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCcWsCommonFacade}
 * </p>
 * <p>
 * Description: Implements the webservice common facade.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author linhart1
 * @date 05.12.20 15:39
 */
public abstract class BCcWsCommonFacade extends BCcCommonFacade {

	protected BCcMarketEO resolveMarket(String aCountryIs2Code) {
		if (StringUtils.isEmpty(aCountryIs2Code)) {
			return null;
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcMarketEO marketEO = systemDAO.getMarketByCountryIso2Code(aCountryIs2Code);
		return marketEO;
	}

	protected BCcMarketMandantEO resolveMarketMandant(String aCountryIs2Code, BCnPsaBrand aPsaBrand) {

		if (StringUtils.isEmpty(aCountryIs2Code) || aPsaBrand == null) {
			return null;
		}

		BCcMarketEO marketEO = resolveMarket(aCountryIs2Code);

		BCcMarketMandantEO marketMandantEO = resolveMarketMandant(marketEO, aPsaBrand);
		return marketMandantEO;
	}

	protected BCcMarketMandantEO resolveMarketMandant(BCcMarketEO aMarketEO, BCnPsaBrand aPsaBrand) {

		if (aMarketEO == null) {
			return null;
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcMarketMandantEO marketMandantEO = null;
		if (BCnPsaBrand.PEUGEOT.equals(aPsaBrand)) {
			marketMandantEO = systemDAO.findMarketMandant(aMarketEO.getMarketId(), BCnMandant.PEUGEOT);
		}
		else if (BCnPsaBrand.CITROEN.equals(aPsaBrand)) {
			marketMandantEO = systemDAO.findMarketMandant(aMarketEO.getMarketId(), BCnMandant.CITROEN);
		}
		else if (BCnPsaBrand.DSA.equals(aPsaBrand)) {
			marketMandantEO = systemDAO.findMarketMandant(aMarketEO.getMarketId(), BCnMandant.DS);
		}
		else if (BCnPsaBrand.OPEL_VAUXHALL.equals(aPsaBrand)) {
			marketMandantEO = systemDAO.findMarketMandant(aMarketEO.getMarketId(), BCnMandant.OPEL);
			if (marketMandantEO == null) {
				marketMandantEO = systemDAO.findMarketMandant(aMarketEO.getMarketId(), BCnMandant.VAUXHALL);
			}
		}
		return marketMandantEO;

	}

	protected BCcMarketMandantEO resolveMarketMandant(String aCountryIs2Code, BCnStellantisBrand aPsaBrand) {

		if (StringUtils.isEmpty(aCountryIs2Code) || aPsaBrand == null) {
			return null;
		}

		BCcMarketEO marketEO = resolveMarket(aCountryIs2Code);

		BCcMarketMandantEO marketMandantEO = resolveMarketMandant(marketEO, aPsaBrand);
		return marketMandantEO;
	}

	protected BCcMarketMandantEO resolveMarketMandant(BCcMarketEO aMarketEO, BCnStellantisBrand aPsaBrand) {

		if (aMarketEO == null) {
			return null;
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcMarketMandantEO marketMandantEO = null;
		if (BCnStellantisBrand.PEUGEOT.equals(aPsaBrand)) {
			marketMandantEO = systemDAO.findMarketMandant(aMarketEO.getMarketId(), BCnMandant.PEUGEOT);
		}
		else if (BCnStellantisBrand.CITROEN.equals(aPsaBrand)) {
			marketMandantEO = systemDAO.findMarketMandant(aMarketEO.getMarketId(), BCnMandant.CITROEN);
		}
		else if (BCnStellantisBrand.DS.equals(aPsaBrand)) {
			marketMandantEO = systemDAO.findMarketMandant(aMarketEO.getMarketId(), BCnMandant.DS);
		}
		else if (BCnStellantisBrand.OPEL_VAUXHALL.equals(aPsaBrand)) {
			marketMandantEO = systemDAO.findMarketMandant(aMarketEO.getMarketId(), BCnMandant.OPEL);
			if (marketMandantEO == null) {
				marketMandantEO = systemDAO.findMarketMandant(aMarketEO.getMarketId(), BCnMandant.VAUXHALL);
			}
		}
		else if (BCnStellantisBrand.FIAT.equals(aPsaBrand)) {
			marketMandantEO = systemDAO.findMarketMandant(aMarketEO.getMarketId(), BCnMandant.FIAT);
		}
		else if (BCnStellantisBrand.ABARTH.equals(aPsaBrand)) {
			marketMandantEO = systemDAO.findMarketMandant(aMarketEO.getMarketId(), BCnMandant.ABARTH);
		}
		else if (BCnStellantisBrand.JEEP.equals(aPsaBrand)) {
			marketMandantEO = systemDAO.findMarketMandant(aMarketEO.getMarketId(), BCnMandant.JEEP);
		}
		else if (BCnStellantisBrand.ALFA_ROMEO.equals(aPsaBrand)) {
			marketMandantEO = systemDAO.findMarketMandant(aMarketEO.getMarketId(), BCnMandant.ALFA_ROMEO);
		}
		else if (BCnStellantisBrand.LANCIA.equals(aPsaBrand)) {
			marketMandantEO = systemDAO.findMarketMandant(aMarketEO.getMarketId(), BCnMandant.LANCIA);
		}
		else if (BCnStellantisBrand.FIAT_PROFESSIONAL.equals(aPsaBrand)) {
			marketMandantEO = systemDAO.findMarketMandant(aMarketEO.getMarketId(), BCnMandant.FIAT_PRO);
		}
		return marketMandantEO;

	}
}
