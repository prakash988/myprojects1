package com.bcpraha.prj.psafs.bl.core.extsys;

import java.util.HashMap;
import java.util.Map;

import javax.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.extsys.ao.BCiExternalAOProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.arcad.BCiExternalArcadProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.bko.BCiExternalBkoProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalCommonProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.dialog.BCiExternalDialogProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.essor.BCiExternalEssorProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.opv.BCiExternalOpvProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.profleets.BCiExternalProfleetsProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.psabank.BCiExternalPsaBankProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.pv.BCiExternalPvProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.sso.BCiExternalPsaSsoProvider;

/**
 * <p>
 * Title: {@link BCcExternalProviderManager}
 * </p>
 * <p>
 * Description: External system provider manager implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 4. 4. 2014 10:11:04
 */
@Service
public class BCcExternalProviderManager implements BCiExternalProviderManager {

	@Autowired
	private BCiExternalArcadProvider arcadProvider;

	@Autowired
	private BCiExternalBkoProvider bkoProvider;

	@Autowired
	private BCiExternalDialogProvider dialogProvider;

	@Autowired
	private BCiExternalEssorProvider essorProvider;

	@Autowired
	private BCiExternalPsaSsoProvider psaSsoProvider;

	@Autowired
	private BCiExternalPsaBankProvider psaBankProvider;

	@Autowired
	private BCiExternalProfleetsProvider profleetsProvider;

	@Autowired
	private BCiExternalAOProvider aoProvider;

	@Autowired
	private BCiExternalOpvProvider opvProvider;

	@Autowired
	private BCiExternalPvProvider pvProvider;

	private final Map<BCcDataId, BCiExternalCommonProvider> providerMap = new HashMap<>();

	@PostConstruct
	protected void initialize() {
		for (BCnMandant mandant : BCnMandant.values()) {
			providerMap.put(arcadProvider.getExternalSystemId(mandant), arcadProvider);
			providerMap.put(bkoProvider.getExternalSystemId(mandant), bkoProvider);
			providerMap.put(dialogProvider.getExternalSystemId(mandant), dialogProvider);
			providerMap.put(essorProvider.getExternalSystemId(mandant), essorProvider);
			providerMap.put(psaSsoProvider.getExternalSystemId(mandant), psaSsoProvider);
			providerMap.put(psaBankProvider.getExternalSystemId(mandant), psaBankProvider);
			providerMap.put(profleetsProvider.getExternalSystemId(mandant), profleetsProvider);
			providerMap.put(aoProvider.getExternalSystemId(mandant), aoProvider);
			providerMap.put(opvProvider.getExternalSystemId(mandant), opvProvider);
		}
	}

	@Override
	public BCiExternalCommonProvider getProvider(BCcDataId aExternalSystemId) {
		BCiExternalCommonProvider provider = providerMap.get(aExternalSystemId);
		if (provider == null) {
			throw new IllegalArgumentException("No provider has been found for the external system (" + aExternalSystemId + ")!");
		}

		return provider;
	}

	@Override
	public BCiExternalArcadProvider getArcadProvider() {
		return arcadProvider;
	}

	@Override
	public BCiExternalBkoProvider getBkoProvider() {
		return bkoProvider;
	}

	@Override
	public BCiExternalDialogProvider getDialogProvider() {
		return dialogProvider;
	}

	@Override
	public BCiExternalEssorProvider getEssorProvider() {
		return essorProvider;
	}

	@Override
	public BCiExternalPsaSsoProvider getPsaSsoProvider() {
		return psaSsoProvider;
	}

	@Override
	public BCiExternalPsaBankProvider getPsaBankProvider() {
		return psaBankProvider;
	}

	@Override
	public BCiExternalProfleetsProvider getProfleetsProvider() {
		return profleetsProvider;
	}

	@Override
	public BCiExternalAOProvider getAOProvider() {
		return aoProvider;
	}

	@Override
	public BCiExternalOpvProvider getOpvProvider() {
		return opvProvider;
	}

	@Override
	public BCiExternalPvProvider getPvProvider() { return pvProvider;	}

}
