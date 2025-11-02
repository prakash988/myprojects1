package com.bcpraha.prj.psafs.bl.core.extsys;

import java.util.HashMap;
import java.util.Map;

import javax.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.arcad.BCiExternalArcadProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.bodistri.BCiExternalBoDistriProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.c1st.BCiExternalC1stProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.carpool.BCiExternalCarPoolProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalCommonProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.contrib.BCiExternalContribProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.BCiExternalCronosProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.dialog.BCiExternalDialogProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.essor.BCiExternalEssorProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.fad.BCiExternalFadProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.fpc.BCiExternalFpcProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.ft.BCiExternalFtProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.geos.BCiExternalGeosProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.BCiExternalIfdbProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.isis.BCiExternalIsisProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.profleets.BCiExternalProfleetsProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.reclid.BCiExternalReclidProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.sdh.BCiExternalSdhProvider;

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
	private BCiExternalCronosProvider cronosProvider;

	@Autowired
	private BCiExternalIsisProvider isisProvider;

	@Autowired
	private BCiExternalProfleetsProvider profleetsProvider;

	@Autowired
	private BCiExternalGeosProvider geosProvider;

	@Autowired
	private BCiExternalFpcProvider fpcProvider;

	@Autowired
	private BCiExternalReclidProvider reclidProvider;

	@Autowired
	private BCiExternalIfdbProvider ifdbProvider;

	@Autowired
	private BCiExternalFtProvider ftProvider;

	@Autowired
	private BCiExternalFadProvider fadProvider;

	@Autowired
	private BCiExternalSdhProvider sdhProvider;

	@Autowired
	private BCiExternalBoDistriProvider boDistriProvider;

	@Autowired
	private BCiExternalC1stProvider c1stProvider;

	@Autowired
	private BCiExternalContribProvider contribProvider;

	@Autowired
	private BCiExternalEssorProvider essorProvider;

	@Autowired
	private BCiExternalDialogProvider dialogProvider;

	@Autowired
	private BCiExternalCarPoolProvider carPoolProvider;

	private final Map<BCcDataId, BCiExternalCommonProvider> providerMap = new HashMap<>();

	@PostConstruct
	protected void initialize() {
		providerMap.put(arcadProvider.getExternalSystemId(), arcadProvider);
		providerMap.put(cronosProvider.getExternalSystemId(), cronosProvider);
		providerMap.put(isisProvider.getExternalSystemId(), isisProvider);
		providerMap.put(profleetsProvider.getExternalSystemId(), profleetsProvider);
		providerMap.put(geosProvider.getExternalSystemId(), geosProvider);
		providerMap.put(fpcProvider.getExternalSystemId(), fpcProvider);
		providerMap.put(reclidProvider.getExternalSystemId(), reclidProvider);
		providerMap.put(sdhProvider.getExternalSystemId(), sdhProvider);
		providerMap.put(boDistriProvider.getExternalSystemId(), boDistriProvider);
		providerMap.put(c1stProvider.getExternalSystemId(), c1stProvider);
		providerMap.put(essorProvider.getExternalSystemId(), essorProvider);
		providerMap.put(ftProvider.getExternalSystemId(), ftProvider);
		providerMap.put(fadProvider.getExternalSystemId(), fadProvider);
		providerMap.put(dialogProvider.getExternalSystemId(), dialogProvider);

		//	providerMap.put(carPoolProvider.getExternalSystemId(),carPoolProvider)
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
	public BCiExternalCronosProvider getCronosProvider() {
		return cronosProvider;
	}

	@Override
	public BCiExternalIsisProvider getIsisProvider() {
		return isisProvider;
	}

	@Override
	public BCiExternalProfleetsProvider getProfleetsProvider() {
		return profleetsProvider;
	}

	@Override
	public BCiExternalGeosProvider getGeosProvider() {
		return geosProvider;
	}

	@Override
	public BCiExternalFpcProvider getFpcProvider() {
		return fpcProvider;
	}

	@Override
	public BCiExternalReclidProvider getReclidProvider() {
		return reclidProvider;
	}

	@Override
	public BCiExternalIfdbProvider getIfdbProvider() {
		return ifdbProvider;
	}

	@Override
	public BCiExternalFtProvider getFtProvider() {
		return ftProvider;
	}

	@Override
	public BCiExternalFadProvider getFadProvider() {
		return fadProvider;
	}

	@Override
	public BCiExternalSdhProvider getSdhProvider() {
		return sdhProvider;
	}

	@Override
	public BCiExternalBoDistriProvider getBoDistriProvider() {
		return boDistriProvider;
	}

	@Override
	public BCiExternalC1stProvider getC1stProvider() {
		return c1stProvider;
	}

	@Override
	public BCiExternalContribProvider getContribProvider() {
		return contribProvider;
	}

	@Override
	public BCiExternalEssorProvider getEssorProvider() {
		return essorProvider;
	}

	@Override
	public BCiExternalDialogProvider getDialogProvider() {
		return dialogProvider;
	}

	@Override
	public BCiExternalCarPoolProvider getCarPoolProvider() {
		return carPoolProvider;
	}
}
