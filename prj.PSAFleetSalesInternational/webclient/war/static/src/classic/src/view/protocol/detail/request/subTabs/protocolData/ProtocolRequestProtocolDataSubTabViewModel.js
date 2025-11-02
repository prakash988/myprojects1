/**
 * Protocol Request - Protocol Data - SubTab ViewModel
 *
 * @author petr.darbujan
 * @since 14.11.2022
 */
Ext.define('PSAFS.view.protocol.detail.request.subTabs.protocolData.ProtocolRequestProtocolDataSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsProtocolRequestProtocolDataSubTabViewModel',

	requires: [
		'BC.data.Store',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'PSAFS.model.protocol.base.ProtocolBenefitOTOModel',
	],

	stores: {
		searchPromoCodeStore: {
			type: 'bcKeyValueStore',
			url: 'protocolRequest/readProtocolDataAvailablePromoCodeList.json',
			proxy: {
				extraParams: {
					protocolRequestId: '{protocolRequestId}'
				}
			}
		},

		currentProtocolBenefitListStore: {
			type: 'bcStore',
			model: 'PSAFS.model.protocol.base.ProtocolBenefitOTOModel',
			proxy: {
				type: 'memory'
			}
		},
	},

	formulas: {
		availableProtocolBenefitListExtraParams: {
			bind: {
				protocolRequestId: '{protocolRequestId}'
			},
			get: function (data) {
				return {
					protocolRequestId: data.protocolRequestId
				}
			}
		}
	},


	data: {
		// private -----------------------------------------------------------------
		/** @type {PSAFS.protocol.request.ProtocolRequestProtocolDataOTO | null} */
		protocolData: null,
		subTabMode: BC.utils.BehaviorUtils.modes.view
	}
});