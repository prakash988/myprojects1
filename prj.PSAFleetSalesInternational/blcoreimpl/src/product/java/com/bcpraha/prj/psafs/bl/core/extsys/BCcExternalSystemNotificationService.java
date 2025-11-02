package com.bcpraha.prj.psafs.bl.core.extsys;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalCommonProvider;

/**
 * <p>
 * Title: {@link BCcExternalSystemNotificationService}
 * </p>
 * <p>
 * Description: External system notification service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.11.2020 10:08
 */
@Service
public class BCcExternalSystemNotificationService implements BCiExternalSystemNotificationService {

	private final Map<BCnExternalSystemNotificationType, List<BCiExternalCommonProvider>> notificationProviderMap = new ConcurrentHashMap<>();
	private final Set<BCcDataId> externalSystemIdSet = new HashSet<>();

	@Override
	public void notifyExternalSystem(BCnExternalSystemNotificationType aNotificationType, BCcDataId aDataId) {
		List<BCiExternalCommonProvider> providers = notificationProviderMap.get(aNotificationType);
		if (providers != null) {
			for (BCiExternalCommonProvider provider : providers) {
				provider.notifyExternalSystem(aNotificationType, aDataId);
			}
		}
	}

	@Override
	public synchronized void subscribe(BCiExternalCommonProvider aExternalCommonProvider) {

		BCcDataId externalSystemId = aExternalCommonProvider.getExternalSystemId();
		if (!externalSystemIdSet.add(externalSystemId)) {
			throw new IllegalArgumentException("The provider is already subscribed! [" + externalSystemId + "]!");
		}

		for (BCnExternalSystemNotificationType externalSystemNotificationType : aExternalCommonProvider.getSupportedNotificationTypeSet()) {
			List<BCiExternalCommonProvider> providers = notificationProviderMap.computeIfAbsent(
					externalSystemNotificationType,
					(e) -> new CopyOnWriteArrayList<>());
			providers.add(aExternalCommonProvider);
		}

	}
}
