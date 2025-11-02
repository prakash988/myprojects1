/**
 * Authorization view model
 *
 * @author bretislav.kindl
 * @since 12.10.2021
 */
Ext.define('PSAFS.view.protocol.authorization.AuthorizationBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsAuthorizationBrowseTabModel',

	requires: [
		'BC.data.GridStore',
		'BC.modelGen.datalist.BaseDataListOTOModel',
		'BC.store.KeyValueStore',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationCarModelBrowseViewOTOModel'
	],

	stores: {
		marketStore: {
			type: 'bcKeyValueStore',
			url: 'authorization/readAvailableMarketList.json',
			tContext: '{tContext}'
		},
		mandantStore: {
			type: 'bcKeyValueStore',
			url: 'authorization/readAvailableMandantList.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					marketId: '{protocolAuthorizationData.protocolAuthorizationFilter.market.id}'
				}
			}
		},
		protocolAuthorizationLevelStore: {
			type: 'bcKeyValueStore',
			url: 'authorization/readAvailableProtocolAuthorizationLevelList.json',
			tContext: '{tContext}'
		},
		discountTypeStore: {
			type: 'bcKeyValueStore',
			url: 'authorization/readAvailableDiscountTypeList.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					marketId: '{protocolAuthorizationData.protocolAuthorizationFilter.market.id}',
					mandantId: '{protocolAuthorizationData.protocolAuthorizationFilter.mandant.id}'
				}
			},
			listeners: {
				load: 'onDiscountTypeStoreLoad'
			},
		},
		gridStore: {
			type: 'bcGridStore',
			url: 'authorization/readProtocolAuthorizationCarModelBrowseView.json',
			model: 'PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationCarModelBrowseViewOTOModel',
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
			proxy: {
				extraParams: '{extraParams}',
				reader: {
					rootProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.data.name,
					totalProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.totalCount.name,
					summaryRootProperty: 'data.' + PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationCarModelBrowseViewOTOModel.metadata.summaryItem.name
				}
			},
			tContext: '{tContext}'
		}
	},

	formulas: {
		extraParams: {
			bind: '{filterITO}',
			get: function (data) {
				if (Ext.isEmpty(data)) {
					return null;
				} else {
					const extraParams = { filter: data };
					return BC.utils.RequestUtils.encodeRequestParams(extraParams);
				}
			}
		},

		title: {
			bind: '{protocolAuthorizationType}',
			get: function (protocolAuthorizationType) {
				if (!Ext.isEmpty(protocolAuthorizationType)) {
					let protocolAuthorizationTypeString = (protocolAuthorizationType === PSAFS.EnumMetadata.protocol.ProtocolAuthorizationType.constants.DISCOUNT.name)
						? PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTabViewModel.DISCOUNT
						: PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTabViewModel.MARGIN;

					return PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTab.TITLE + ' - ' + protocolAuthorizationTypeString;
				}
				return PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTab.TITLE;
			}
		},

		discountTypeDisabled: {
			get: function (get) {
				let protocolAuthorizationData = get('protocolAuthorizationData'),
					market = get('protocolAuthorizationData.protocolAuthorizationFilter.market'),
					mandant = get('protocolAuthorizationData.protocolAuthorizationFilter.mandant');
				return !(!Ext.isEmpty(protocolAuthorizationData) && !Ext.isEmpty(market) && !Ext.isEmpty(mandant));
			}
		},

		discountTypeLabel: {
			get: function (get) {
				let protocolAuthorizationType = get('protocolAuthorizationType');
				return (protocolAuthorizationType === PSAFS.EnumMetadata.protocol.ProtocolAuthorizationType.constants.DISCOUNT.name)
					? PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTab.combobox.label.DISCOUNTTYPE
					: PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTab.combobox.label.MARGIN_TYPE
			}
		},

		unusedPromoCodesIncludedDisabled: {
			get: function (get) {
				let protocolLevel = get('protocolAuthorizationData.protocolAuthorizationFilter.protocolLevel.id');
				return (protocolLevel !== PSAFS.EnumMetadata.protocol.authorization.ProtocolAuthorizationProtocolLevel.constants.ALL.name);
			}
		}
	},

	data: {
		protocolAuthorizationData: null,
		protocolAuthorizationId: null,
		protocolAuthorizationRestrictionId: null,
		protocolAuthorizationType: null,
		filterITO: null,
		gridConfig: null,
		gridHidden: true,
		selectedRecord: null,

		//PSAFSI-1347 Authorization grid : error message when importing excel file
		//PDA quick fix -> Dialog's "Import" button has to be disabled until we receive documentId from server
		importDocumentId: null
	}
});