/**
 * transport Planning Parameter Detail Dialog Controller
 *
 * @author Vivek.gn
 * @since 21-06-2021
 */
Ext.define('SDBP.view.admin.parameter.transport.detail.TransportPlanningParameterDetailDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdbpTransportPlanningParameterDetailDialogController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'BC.utils.RequestUtils',
		'SDBP.i18n',
		'SDBP.modelGen.admin.planning.ChangedTransportPlanningParameterITOModel',
		'SDBP.modelGen.admin.planning.NewTransportPlanningParameterITOModel'
	],

	uses: [
		'BC.utils.DateUtils'
	],

	onRefresh: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			url = vm.get('dialogMode') === BC.utils.BehaviorUtils.modes.create ?
				'admin/planning/readTransportPlanningParameterDetailForNew.json' :
				'admin/planning/readTransportPlanningParameterDetail.json',
			params = { transportPlanningParameterId: vm.get('transportPlanningParameterId') };

		v.setLoading(true);

		if (vm.get('dialogMode') === BC.utils.BehaviorUtils.modes.create) {   //it means copy
			vm.set('transportPlanningParameterId', null);
		}

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/** @type {SDBP.admin.planning.TransportPlanningParameterDetailOTO} */
				const data = result.data;
				if (result.success && data) {
					data.validSince = Ext.Date.parse(data.validSince, BC.utils.DateUtils.formats.SERVER);
					data.validUntil = Ext.Date.parse(data.validUntil, BC.utils.DateUtils.formats.SERVER);
					vm.set('validSinceOrig', data.validSince);
					vm.set('validUntilOrig', data.validUntil);

					vm.set('transportPlanningParameterDetailData', data);
					vm.set('transportPlanningParameterCreationPermissionLevel', data.transportPlanningParameterCreationPermissionLevel);
					vm.set('transportPlanningParameterDeletionPermissionLevel', data.transportPlanningParameterDeletionPermissionLevel);
					vm.set('transportPlanningParameterModificationPermissionLevel', data.transportPlanningParameterModificationPermissionLevel);
					vm.getStore('carModelListStore').loadRawData(data.carModelList)
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();
	},

	onCloseDialog: function () {
		this.getView().destroy();
	},

	onEditCancel: function () {
		let me = this,
			vm = me.getViewModel();

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
			function (choice) {
				if (choice === 'yes') {
					vm.set('dialogMode', BC.utils.BehaviorUtils.modes.view);
					me.onRefresh();
				}
			}
		);
	},

	onEdit: function () {
		this.getViewModel().set('dialogMode', BC.utils.BehaviorUtils.modes.edit);
	},

	onBtnCopy: function () {
		this.getViewModel().set('dialogMode', BC.utils.BehaviorUtils.modes.create);
		this.getViewModel().set('transportPlanningParameterDetailData', null);
		this.onRefresh();
	},

	onSave: function () {
		const me = this,
			v = me.getView();

		if (!v.down('form').isValid()) {
			return;
		}

		if (!this.isCarModelListValid()) {
			return;
		}

		const vm = me.getViewModel(),
			changedData = vm.get('dialogMode') === BC.utils.BehaviorUtils.modes.create ?
				me.createNewTransportPlanningParameterITO() :
				me.createChangedTransportPlanningParameterITO(),
			params = BC.utils.RequestUtils.encodeRequestParams(changedData),
			url = vm.get('dialogMode') === BC.utils.BehaviorUtils.modes.create ?
				'admin/planning/createTransportPlanningParameter.json' :
				'admin/planning/modifyTransportPlanningParameter.json';

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: params,
			})
			.then(function (result) {
				/** @type{SDBP.admin.planning.PlanningParameterOperationResultOTO} */
				const data = result.data;


				v.processResponse(data, function () {
					vm.set('transportPlanningParameterId', data.planningParameterId);
					vm.set('dialogMode', BC.utils.BehaviorUtils.modes.view);
					me.onRefresh();
				});

			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @returns {boolean}
	 * @private
	 */
	isCarModelListValid: function () {
		/** @type {SDBP.admin.planning.TransportPlanningParameterDetailOTO} */
		const data = this.getViewModel().get('transportPlanningParameterDetailData');

		if (Ext.isEmpty(data.fieldDescriptorList)) {
			return true;
		}
		let isValid = true;
		for (let i = 0; i < data.fieldDescriptorList.length; i++) {
			if (data.fieldDescriptorList[i].fieldName === 'carModelList' && data.fieldDescriptorList[i].mandatory) {
				if (this.getStore('carModelListStore').getCount() === 0) {
					isValid = false;
					BC.utils.MessageUtils.showWarning(SDBP.i18n.text.view.admin.parameter.transport.detail.TransportPlanningParameterDetail.msg.CUSTOMER_CATEGORY_IS_MANDATORY,);
				}
				break;
			}
		}
		return isValid;
	},

	createChangedTransportPlanningParameterITO: function (approvalsEnabledValue) {
		let vm = this.getViewModel(),
			r = vm.get('transportPlanningParameterDetailData');

		r = BC.utils.RecordUtils.getByTOMetadata(r, SDBP.modelGen.admin.planning.ChangedTransportPlanningParameterITOModel.metadata);
		r.carModelList = BC.utils.RecordUtils.idsOf(this.getStore('carModelListStore').getRange());

		return r;
	},

	createNewTransportPlanningParameterITO: function () {
		let vm = this.getViewModel(),
			r = vm.get('transportPlanningParameterDetailData');

		r = BC.utils.RecordUtils.getByTOMetadata(r, SDBP.modelGen.admin.planning.NewTransportPlanningParameterITOModel.metadata);
		r.carModelList = BC.utils.RecordUtils.idsOf(this.getStore('carModelListStore').getRange());

		return r;
	},

	onDelete: function () {
		let me = this,
			v = me.getView(),
			vm = this.getViewModel(),
			params = {
				transportPlanningParameterId: vm.get('transportPlanningParameterId'),
				changeTimestamp: vm.get('transportPlanningParameterDetailData').changeTimestamp
			};

		Ext.MessageBox.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (btn) {
			if (btn === 'yes') {
				v.setLoading();

				BC.utils.RequestUtils
					.ajax({
						url: 'admin/planning/deleteTransportPlanningParameter.json',
						params: BC.utils.RequestUtils.encodeRequestParams(params)
					})
					.then(function (result) {
						v.processResponse(result.data, function () {
							v.destroy();
						});

					})
					.always(v.setLoading.bind(v, false))
					.done();
			}
		});
	},

	onHistoryBtnClick: function () {
		this.getView().getTransportPlanningParameterHistoryDialog().show();
	},

	onCloseHistoryDialog: function () {
		this.getView().getTransportPlanningParameterHistoryDialog().hide();
	},

	reloadTransportPlanningHistoryGrid: function () {
		this.getViewModel().getStore('transportPlanningHistoryGridStore').load();
	}
});