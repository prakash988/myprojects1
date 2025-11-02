/**
 * Protocol Grid ViewModel
 * - will be used as:
 *      - mainTab for "Global     protocol list"
 *      - subTab  for "Customer's protocol list"
 *
 * @author Vivek.gn
 * @since 24-09-2020
 */
Ext.define('PSAFS.component.grid.protocol.ProtocolGridViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsProtocolGridViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.EnumMetadata',
		'BC.data.GridStore',
		'BC.modelGen.datalist.BaseDataListOTOModel',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.protocol.ProtocolItemOTOModel'
	],

	uses: [
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.ProtocolBrowseViewOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'protocol/readProtocolBrowse.json',
			model: 'PSAFS.modelGen.protocol.ProtocolItemOTOModel',
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
			proxy: {
				extraParams: {
					customerId: '{customerId}'
				},
				reader: {
					rootProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.data.name,
					totalProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.totalCount.name
				}
			},
			tContext: '{tContext}'
		},

		protocolTypeNamesStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'protocol/readAvailableFilterProtocolTypeNameList.json'
		},
		paymentTermLeadTimeTypeNameStore: {
			type: 'bcKeyValueStore',
			url: 'protocol/readAvailableFilterPaymentTermLeadTimeTypeNameList.json',
			tContext: '{tContext}',
			addEmptyValue: true
		}

	},

	formulas: {
		createProtocolBtnTooltip: {
			bind: '{' + PSAFS.modelGen.protocol.ProtocolBrowseViewOTOModel.metadata.protocolCreationProblemList.name + '}',
			get: function (protocolCreationProblemList) {
				let r = '';
				if (!Ext.isEmpty(protocolCreationProblemList)) {
					for (let i = 0; i < protocolCreationProblemList.length; i++) {
						r += protocolCreationProblemList[i] + '</br>';
					}
				}
				return (Ext.isEmpty(r)) ? PSAFS.i18n.text.CREATE_PROTOCOL : r;
			}
		},

		protocolMassCreationBtnTooltip: {
			bind: '{' + PSAFS.modelGen.protocol.ProtocolBrowseViewOTOModel.metadata.customerProtocolMassCreationProblemList.name + '}',
			get: function (customerProtocolMassCreationProblemList) {
				let r = '';
				if (!Ext.isEmpty(customerProtocolMassCreationProblemList)) {
					for (let i = 0; i < customerProtocolMassCreationProblemList.length; i++) {
						r += customerProtocolMassCreationProblemList[i] + '</br>';
					}
				}
				return (Ext.isEmpty(r))
					? EXT.i18n.Localizator.createKey(PSAFS, '$$component.grid.protocol.ProtocolGrid.button.multiBrand||Create Multi Brand Protocols##')
					: r;
			}
		},

		createProtocolBtnStyle: {
			bind: '{' + PSAFS.modelGen.protocol.ProtocolBrowseViewOTOModel.metadata.protocolCreationProblemList.name + '}',
			get: function (protocolCreationProblemList) {
				return (Ext.isEmpty(protocolCreationProblemList))
					? {}
					: { border: 'solid 1px red' };
			}
		},

		protocolMassCreationBtnStyle: {
			bind: '{' + PSAFS.modelGen.protocol.ProtocolBrowseViewOTOModel.metadata.customerProtocolMassCreationProblemList.name + '}',
			get: function (customerProtocolMassCreationProblemList) {
				return (Ext.isEmpty(customerProtocolMassCreationProblemList))
					? {}
					: { border: 'solid 1px red' };
			}
		},

		contextMenuCogHidden: {
			bind: '{' + PSAFS.modelGen.protocol.ProtocolBrowseViewOTOModel.metadata.protocolCarModelOverlappingReportGenerationPermissionLevel.name + '}',
			get: function (permission) {
				if (BC.utils.BehaviorUtils.isEnabled(permission)) {
					return false;
				} else {
					return true;
				}
			}
		}
	},

	data: {
		// customerId is optional a locate  in the patent VM (CustomerDetailViewModel) when this view is reused as Customer's subTab
		// gridConfig is            located in the patent VM (ProtocolBrowseTab) when this view is reused as Customer's subTab
		//------------------------------------------------------------------------------------------------
		selectedRecord: null,
		protocolCreationPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN,
		protocolSolicitationCreationPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN,
		customerProtocolMassCreationPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN,
		protocolCreationProblemList: null,
		customerProtocolMassCreationProblemList: null,
		pagingLoadParams: {
			url: 'protocol/readProtocolBrowseTotalCount.json'
		},

	}
});