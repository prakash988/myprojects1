package com.bcpraha.prj.hdsm.bl.core.extsys;

import java.util.HashMap;
import java.util.Map;

import javax.annotation.PostConstruct;

import org.springframework.stereotype.Service;

import com.bcpraha.prj.hdsm.bl.core.extsys.common.BCiExternalCommonProvider;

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

	private final Map<Long, BCiExternalCommonProvider> providerMap = new HashMap<>();

	@PostConstruct
	protected void initialize() {
//		for (BCnMandant mandant : BCnMandant.values()) {
//			providerMap.put(hyundaiSsoProvider.getExternalSystemId(mandant), hyundaiSsoProvider);
//		}
	}

	@Override
	public BCiExternalCommonProvider getProvider(Long aExternalSystemId) {
		BCiExternalCommonProvider provider = providerMap.get(aExternalSystemId);
		if (provider == null) {
			throw new IllegalArgumentException("No provider has been found for the external system (" + aExternalSystemId + ")!");
		}

		return provider;
	}

}
