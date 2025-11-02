/**
 * Financial Approval Tooltip Dialog Controller
 *
 * @author bretislav.kindl
 * @since 11.10.2022
 */
Ext.define('PSAFS.view.admin.financialApproval.tooltip.dialog.FinancialApprovalTooltipDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsFinancialApprovalTooltipDialogController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.RecordUtils',
		'PSAFS.modelGen.admin.finance.tooltip.ChangedFinancialApprovalTooltipITOModel',
		'PSAFS.modelGen.admin.finance.tooltip.NewFinancialApprovalTooltipITOModel'
	],

	onRefresh: function () {
		const v = this.getView();

		v.setLoading(true);

		const me = this,
			vm = this.getViewModel(),
			url = (this.isCreate(vm))
				? 'admin/financialApproval/tooltip/readFinancialApprovalTooltipDetailForNew.json'
				: 'admin/financialApproval/tooltip/readFinancialApprovalTooltipDetail.json',
			params = (this.isCreate(vm))
				? {}
				: { financialApprovalTooltipId: vm.get('financialApprovalTooltipId') };

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/** @type{PSAFS.admin.finance.tooltip.FinancialApprovalTooltipDetailOTO} */
				const data = result.data;

				if (result.success === true && data) {
					vm.set('dialogData', data);
				}

			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onEdit: function (component, e) {
		this.getViewModel().set('dialogMode', BC.utils.BehaviorUtils.modes.edit);
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onCancelEdit: function (component, e) {
		if (this.getViewModel().get('dialogMode') === BC.utils.BehaviorUtils.modes.edit) {
			this.getViewModel().set('dialogMode', BC.utils.BehaviorUtils.modes.view);
			this.onRefresh();
		} else {
			this.getView().destroy();
		}
	},

	onSave: function () {
		const me = this,
			v = this.getView();

		v.setLoading(true);

		if (!v.getForm().isValid()) {
			v.setLoading(false);
			return;
		}

		const vm = this.getViewModel(),
			url = (this.isCreate(vm))
				? 'admin/financialApproval/tooltip/createFinancialApprovalTooltip.json'
				: 'admin/financialApproval/tooltip/modifyFinancialApprovalTooltip.json',
			params = (this.isCreate(vm))
				? this.createNewFinancialApprovalTooltipConfigurationITO(vm)
				: this.createChangedFinancialApprovalTooltipConfigurationITO(vm);

		this.doSave(url, params);
	},

	/**
	 * @param {Ext.app.ViewModel} vm
	 * @return {PSAFS.admin.finance.tooltip.NewFinancialApprovalTooltipITO}
	 */
	createNewFinancialApprovalTooltipConfigurationITO: function (vm) {
		/** @type {PSAFS.admin.finance.tooltip.NewFinancialApprovalTooltipITO} */
		const r = BC.utils.RecordUtils.getByTOMetadata(vm.get('dialogData'), PSAFS.modelGen.admin.finance.tooltip.NewFinancialApprovalTooltipITOModel.metadata);
		return r;
	},

	/**
	 * @param {Ext.app.ViewModel} vm
	 * @return {PSAFS.admin.finance.tooltip.ChangedFinancialApprovalTooltipITO}
	 */
	createChangedFinancialApprovalTooltipConfigurationITO: function (vm) {
		/** @type {PSAFS.admin.finance.tooltip.ChangedFinancialApprovalTooltipITO} */
		const r = BC.utils.RecordUtils.getByTOMetadata(vm.get('dialogData'), PSAFS.modelGen.admin.finance.tooltip.ChangedFinancialApprovalTooltipITOModel.metadata);
		return r;
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onDelete: function (component, e) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		BC.Msg.confirm(
			BC.i18n.text.common.dlg.confirm.TITLE,
			PSAFS.i18n.text.common.msg.DELETE_ITEM_CONFIRMATION,
			function (button) {
				if (button === 'yes') {

					v.setLoading();

					const params = {
						financialApprovalTooltipId: vm.get('financialApprovalTooltipId'),
						changeTimestamp: vm.get('dialogData.changeTimestamp')
					};

					BC.utils.RequestUtils
						.ajax({
							url: 'admin/financialApproval/tooltip/deleteFinancialApprovalTooltip.json',
							params: BC.utils.RequestUtils.encodeRequestParams(params),
						})
						.then(function (result) {
							if (result.success) {
								v.fireEvent('datachanged');
								v.destroy();
							}
						})
						.always(v.setLoading.bind(v, false))
						.done();
				}
			});
	},

	doSave: function (url, params) {
		const v = this.getView(),
			vm = this.getViewModel(),
			me = this;

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				const data = result.data;

				if (result.success === true) {
					if (me.isCreate(vm)) {
						vm.set('financialApprovalTooltipId', data.id);
					}
					v.fireEvent('datachanged');
					vm.set('dialogMode', BC.utils.BehaviorUtils.modes.view);
					me.onRefresh();
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {Ext.app.ViewModel} vm
	 * @returns {boolean}
	 */
	isCreate: function (vm) {
		return (vm.get('dialogMode') === BC.utils.BehaviorUtils.modes.create);
	},
});