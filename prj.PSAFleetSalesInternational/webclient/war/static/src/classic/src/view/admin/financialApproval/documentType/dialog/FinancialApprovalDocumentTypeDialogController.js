/**
 * Financial Approval Document Type - Dialog - Controller
 *
 * @author petr.darbujan
 * @since 17.08.2022
 */
Ext.define('PSAFS.view.admin.financialApproval.documentType.dialog.FinancialApprovalDocumentTypeDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsFinancialApprovalDocumentTypeDialogController',

	requires: [
		'PSAFS.i18n'
	],

	uses: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.RecordUtils',
		'PSAFS.modelGen.admin.finance.document.ChangedFinancialApprovalDocumentTypeITOModel',
		'PSAFS.modelGen.admin.finance.document.NewFinancialApprovalDocumentTypeITOModel'
	],

	onRefresh: function () {
		const v = this.getView();

		v.setLoading(true);

		const me = this,
			vm = this.getViewModel(),
			url = (this.isCreate(vm))
				? 'admin/financialApproval/documentType/readDocumentTypeDetailForNew.json'
				: 'admin/financialApproval/documentType/readDocumentTypeDetail.json',
			params = (this.isCreate(vm))
				? {}
				: { documentTypeId: vm.get('documentTypeId') };


		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/** @type{PSAFS.admin.finance.document.FinancialApprovalDocumentTypeDetailOTO} */
				const data = result.data;
				const cAuthorizationRuleType = PSAFS.EnumMetadata.finance.FinancialApprovalAuthorizationRuleType.constants;

				if (result.success === true && data) {
					vm.set('documentTypeDetail', data);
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
		const v = this.getView();

		v.setLoading(true);

		if (!v.getForm().isValid()) {
			v.setLoading(false);
			return;
		}

		const vm = this.getViewModel(),
			url = (this.isCreate(vm))
				? 'admin/financialApproval/documentType/createDocumentType.json'
				: 'admin/financialApproval/documentType/modifyDocumentType.json',
			params = (this.isCreate(vm))
				? this.createNewFinancialApprovalDocumentTypeITO(vm)
				: this.createChangedFinancialApprovalDocumentTypeITO(vm);

		params.forceUpdate = false;

		this.doSave(url, params);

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
						vm.set('documentTypeId', data.id);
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

	/**
	 * @param {Ext.app.ViewModel} vm
	 * @return {PSAFS.admin.finance.document.NewFinancialApprovalDocumentTypeITO}
	 */
	createNewFinancialApprovalDocumentTypeITO: function (vm) {
		/** @type {PSAFS.admin.finance.document.NewFinancialApprovalDocumentTypeITO} */
		const r = BC.utils.RecordUtils.getByTOMetadata(vm.get('documentTypeDetail'), PSAFS.modelGen.admin.finance.document.NewFinancialApprovalDocumentTypeITOModel.metadata);
		return r;
	},

	/**
	 * @param {Ext.app.ViewModel} vm
	 * @return {PSAFS.admin.finance.document.ChangedFinancialApprovalDocumentTypeITO}
	 */
	createChangedFinancialApprovalDocumentTypeITO: function (vm) {
		/** @type {PSAFS.admin.finance.document.ChangedFinancialApprovalDocumentTypeITO} */
		const r = BC.utils.RecordUtils.getByTOMetadata(vm.get('documentTypeDetail'), PSAFS.modelGen.admin.finance.document.ChangedFinancialApprovalDocumentTypeITOModel.metadata);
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
						documentTypeId: vm.get('documentTypeId'),
						changeTimestamp: vm.get('documentTypeDetail.changeTimestamp')
					};

					BC.utils.RequestUtils
						.ajax({
							url: 'admin/financialApproval/documentType/deleteDocumentType.json',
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
	}

	,


});