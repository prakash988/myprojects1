/**
 * Protocol History Controller
 *
 * @author bretislav.kindl
 * @since 24.05.2021
 */
Ext.define('PSAFS.view.protocol.protocolHistory.ProtocolHistoryController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsProtocolHistoryController',

	requires: [
		'BC.utils.LinkUtils',
		'PSAFS.component.grid.protocol.RequestForDiscountBrowseTab',
		'PSAFS.modelGen.protocol.ProtocolHistoryBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.ProtocolHistoryItemOTOModel',
		'PSAFS.view.finance.approval.browse.FinancialApprovalBrowseTab',
		'PSAFS.view.main.MainTabPanel',
		'PSAFS.view.protocol.ProtocolRequestBrowseView'
	],

	onGridStoreResponseData: function (store, data) {
		const vm = this.getViewModel(),
			/** @type {PSAFS.protocol.ProtocolHistoryBrowseViewOTO} */
			d = data.data;

		vm.set(
			PSAFS.modelGen.protocol.ProtocolHistoryBrowseViewOTOModel.metadata.protocolHistoryListExportPermissionLevel.name,
			d.protocolHistoryListExportPermissionLevel
		);

		vm.set(
			PSAFS.modelGen.protocol.ProtocolHistoryBrowseViewOTOModel.metadata.viewProtocolRequestListPermissionLevel.name,
			d.viewProtocolRequestListPermissionLevel
		);
		vm.set(
			PSAFS.modelGen.protocol.ProtocolHistoryBrowseViewOTOModel.metadata.viewFinancialApprovalListPermissionLevel.name,
			d.viewFinancialApprovalListPermissionLevel
		);
	},

	onRefresh: function () {
		const store = this.getViewModel().getStore('gridStore');

		if (store) {
			store.reload();
		}
	},

	onRequestRenderer: function (value, opts, record) {
		if (Ext.isEmpty(value)) {
			return '';
		} else {
			return BC.utils.LinkUtils.generateLink(value, function () {
				PSAFS.MainTabPanel.openProtocolRequestDetailTab(record.get(
						PSAFS.modelGen.protocol.ProtocolHistoryItemOTOModel.metadata.protocolId.name),
					record.get(PSAFS.modelGen.protocol.ProtocolHistoryItemOTOModel.metadata.protocolRequestId.name))
			});
		}
	},

	onFawRenderer: function (value, opts, record) {
		if (Ext.isEmpty(value)) {
			return '';
		} else {
			return BC.utils.LinkUtils.generateLink(value, function () {
				PSAFS.MainTabPanel.openFinancialApprovalDetail(record.get(PSAFS.modelGen.protocol.ProtocolHistoryItemOTOModel.metadata.financialApprovalId.name));
			});
		}
	},

	onNationalRenderer: function (value, opts, record) {
		if (Ext.isEmpty(value)) {
			return '';
		} else {
			return BC.utils.LinkUtils.generateLink(value, function () {
				PSAFS.MainTabPanel.openCustomerDetailTab(record.get(PSAFS.modelGen.protocol.ProtocolHistoryItemOTOModel.metadata.customerId.name))
			});
		}
	},

	onDealerRenderer: function (value, opts, record) {
		if (Ext.isEmpty(value)) {
			return '';
		} else {
			return BC.utils.LinkUtils.generateLink(value, function () {
				PSAFS.MainTabPanel.openDealerDetailTab(record.get(PSAFS.modelGen.protocol.ProtocolHistoryItemOTOModel.metadata.dealerId.name))
			});
		}
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onBtnProtocolCRs: function (component, e) {
		const me = this,
			vm = me.getViewModel(),
			protocolId = vm.get('protocolId'),
			browseGridConfig = PSAFS.EnumMetadata.grid.ProtocolRequestGridViewType.constants.PROTOCOL_HISTORY.name;

		PSAFS.MainTabPanel.openTab({
			xtype: 'psafsProtocolRequestBrowseView',
			viewModel: {
				data: {
					protocolIdFilter: protocolId,
					gridConfig: {
						gridConfigCode: browseGridConfig,
					},
				}
			}
		});
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onBtnProtocolFAWs: function (component, e) {
		const me = this,
			vm = me.getViewModel(),
			protocolId = vm.get('protocolId'),
			browseGridConfig = PSAFS.EnumMetadata.grid.FinancialApprovalGridViewType.constants.PROTOCOL_HISTORY.name;

		PSAFS.MainTabPanel.openTab({
			xtype: 'psafsFinancialApprovalBrowseTab',
			viewModel: {
				data: {
					gridConfig: browseGridConfig,
					protocolId: protocolId
				}
			}
		});
	}
});