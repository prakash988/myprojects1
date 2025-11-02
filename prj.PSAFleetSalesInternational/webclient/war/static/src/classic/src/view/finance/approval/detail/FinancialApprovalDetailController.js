/**
 * Financial Approval Detail Controller
 *
 * @author bretislav.kindl
 * @since 17.05.2022
 */
Ext.define('PSAFS.view.finance.approval.detail.FinancialApprovalDetailController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsFinancialApprovalDetailController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'BC.utils.LinkUtils',
		'BC.utils.RecordUtils',
		'PSAFS.modelGen.finance.approval.FinancialApprovalDetailOTOModel',
		'PSAFS.modelGen.finance.approval.base.NewFinancialApprovalITOModel',
		'PSAFS.view.finance.approval.detail.stateDialog.FinancialApprovalStateModificationDialog',
	],

	onRender: function () {
		this.getView().setLoading(true);
		// Make sure all the required formulae are evaluated first (this is necessary for the initial load)
		this.getViewModel().notify();
		this.onRefresh();
	},

	onRefresh: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			mode = vm.get('tabMode'),
			url = mode === BC.utils.BehaviorUtils.modes.create ? 'finance/readFinancialApprovalDetailForNew.json' : 'finance/readFinancialApprovalDetail.json';

		let params;
		if (mode === BC.utils.BehaviorUtils.modes.create) {
			params = {
				customerId: vm.get('customerId'),
				protocolId: vm.get('protocolId'),
				protocolRequestId: vm.get('protocolRequestId'),
				profitabilityStudyId: vm.get('profitabilityStudyId')
			};
		} else {
			params = {
				financialApprovalId: vm.get('financialApprovalId')
			};
		}

		v.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: params,
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
					/**
					 * @type {PSAFS.finance.approval.FinancialApprovalDetailOTO} data
					 */
					const data = result.data;

					if (result.success && data) {
						BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
							vm.set('financialApprovalRecord', data);
							vm.notify();
						});
					}
				}
			).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {String} value
	 * @returns {String}
	 * @private
	 */
	customerLegalNameRenderer: function (value) {
		/** @type{PSAFS.finance.approval.FinancialApprovalDetailOTO} data */
		const financialApprovalRecord = this.getViewModel().get('financialApprovalRecord');

		return (financialApprovalRecord && BC.utils.BehaviorUtils.isEnabled(financialApprovalRecord.customerViewingPermissionLevel))
			? BC.utils.LinkUtils.generateLink(value, function () {
				PSAFS.MainTabPanel.openCustomerDetailTab(financialApprovalRecord.customerId);
			})
			: value;
	},

	/**
	 * @param {String} value
	 * @returns {String}
	 * @private
	 */
	profitabilityStudyCodeRenderer: function (value) {
		/** @type{PSAFS.finance.approval.FinancialApprovalDetailOTO} data */
		const financialApprovalRecord = this.getViewModel().get('financialApprovalRecord');

		return (financialApprovalRecord && BC.utils.BehaviorUtils.isEnabled(financialApprovalRecord.externalProfitabilityStudyViewingPermissionLevel))
			? BC.utils.LinkUtils.generateLink(value, function () {
				window.open(financialApprovalRecord.externalProfitabilityStudyUrl, '_blank');
			})
			: value;
	},

	/**
	 * @param {String} value
	 * @returns {String}
	 * @private
	 */
	protocolCodeRenderer: function (value) {
		/** @type{PSAFS.finance.approval.FinancialApprovalDetailOTO} data */
		const financialApprovalRecord = this.getViewModel().get('financialApprovalRecord');

		return (financialApprovalRecord && BC.utils.BehaviorUtils.isEnabled(financialApprovalRecord.protocolViewingPermissionLevel))
			? BC.utils.LinkUtils.generateLink(value, function () {
				PSAFS.MainTabPanel.openProtocolDetailTab(financialApprovalRecord.protocolId);
			})
			: value;
	},

	/**
	 * @param {String} value
	 * @returns {String}
	 * @private
	 */
	protocolRequestCodeRenderer: function (value) {
		/** @type{PSAFS.finance.approval.FinancialApprovalDetailOTO} data */
		const financialApprovalRecord = this.getViewModel().get('financialApprovalRecord');

		return (financialApprovalRecord && BC.utils.BehaviorUtils.isEnabled(financialApprovalRecord.protocolRequestViewingPermissionLevel))
			? BC.utils.LinkUtils.generateLink(value, function () {
				PSAFS.MainTabPanel.openProtocolRequestDetailTab(financialApprovalRecord.protocolId, financialApprovalRecord.protocolRequestId);
			})
			: value;
	},

	/**
	 * @param {Object | null} value
	 * @returns {String}
	 * @private
	 */
	cancellationReasonRenderer: function (value) {
		return (value)
			? '&nbsp;(' + value.text + ')'
			: '';
	},

	/**
	 *
	 * @param {DataChanged} dataChangedArgs
	 */
	onSlaveTabDataChanged: function (dataChangedArgs) {

		var v = this.getView();

		if (v.hasListener('datachanged')) {
			v.fireEvent('datachanged', dataChangedArgs);
		}

		this.onRefresh(dataChangedArgs);
	},

	createApproval: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		let params = BC.utils.RecordUtils.getByTOMetadata(vm.get('financialApprovalRecord'), PSAFS.modelGen.finance.approval.base.NewFinancialApprovalITOModel.metadata);

		v.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'finance/createFinancialApproval.json',
				params: params,
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
					if (result.success) {
						vm.set('financialApprovalId', result.data.id);
						vm.set('tabMode', BC.utils.BehaviorUtils.modes.view);
						if (v.hasListener('datachanged')) {
							v.fireEvent('datachanged');
						}
						me.onRefresh();
					}
				}
			).always(v.setLoading.bind(v, false))
			.done();
	},

	onDelete: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		let params = {
			financialApprovalId: vm.get('financialApprovalRecord.' + PSAFS.modelGen.finance.approval.FinancialApprovalDetailOTOModel.metadata.financialApprovalId.name),
			changeTimestamp: vm.get('financialApprovalRecord.' + PSAFS.modelGen.finance.approval.FinancialApprovalDetailOTOModel.metadata.changeTimestamp.name)
		};

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'finance/deleteFinancialApproval.json',
				params: params,
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
					if (result.success) {
						BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
							if (v.hasListener('datachanged')) {
								v.fireEvent('datachanged');
							}
							if (Ext.Element.getActiveElement()) {
								Ext.get(Ext.Element.getActiveElement()).blur()//removes focus, fixes error while destroying panel right after save
							}
							v.destroy();
						});
					}
				}
			).always(v.setLoading.bind(v, false))
			.done();
	},

	stateButtonClick: function () {
		const me = this,
			v = me.getView();
		let dlg = v.add({
			xtype: 'psafsFinancialApprovalStateModificationDialog'
		});
		dlg.on('datachanged', () => {
			v.fireEvent('datachanged');
			me.onRefresh();
		});
		dlg.show();
	},

	/**
	 * @param {String} mode
	 * @param {BC.view.tab.TabPanel} slaveTab
	 * @param {String} oldMode
	 */
	onActiveSubTabModeChange: function (mode, slaveTab, oldMode) {
		this.lookupReference('statusButton').setDisabled(!(mode === BC.utils.BehaviorUtils.modes.view));
	}
});