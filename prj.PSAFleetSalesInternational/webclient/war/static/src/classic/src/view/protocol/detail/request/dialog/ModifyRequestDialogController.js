/**
 * Modify Request Dialog Controller
 *
 * @author bretislav.kindl
 * @since 15.01.2021
 */
Ext.define('PSAFS.view.protocol.detail.request.dialog.ModifyRequestDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsModifyRequestDialogController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.DateUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'PSAFS.modelGen.protocol.request.ProtocolRequestAssignmentITOModel',
		'PSAFS.modelGen.protocol.request.ProtocolRequestCarModelITOModel'
	],

	onRefresh: function (protocolRequestId = null) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			params = {};

		params.protocolRequestId = protocolRequestId;
		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'protocolRequest/readProtocolRequestAssignment.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				/** @type {PSAFS.protocol.request.ProtocolRequestAssignmentOTO} */
				const data = result.data;
				if (result.success) {
					me.loadPromoCodeStore(vm.get('searchPromoCodeStore'), data.protocolRequestId, data.protocolType.id);
					me.getStore('promoCodeStore').loadRawData(data.promoCodeList);
					vm.set('protocolRequestAssignmentData', data);
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onClose: function (component, e) {
		if (this.destroyed){
			return;
		}
		const me = this,
			vm = me.getViewModel(),
			v = me.getView();
		vm.set('protocolRequestAssignmentData', null);
		vm.set('promoCodeContainsData',null);
		vm.getStore('promoCodeStore').removeAll();
		vm.getStore('searchPromoCodeStore').removeAll();
		vm.getStore('protocolTypeStore').removeAll();
		v.hide();
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onOk: function (component, e) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			/** @type {PSAFS.protocol.request.ProtocolRequestAssignmentOTO} */
			record = vm.get('protocolRequestAssignmentData'),
			url = 'protocolRequest/modifyProtocolRequestAssignment.json';
		var convertedMetadata = record,
			promoCodeList = [];
		vm.getStore('promoCodeStore').getData().items.forEach((item) => (promoCodeList.push(item.id)));
		convertedMetadata.promoCodeList = promoCodeList;

		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(BC.utils.RecordUtils.getByTOMetadata(convertedMetadata, PSAFS.modelGen.protocol.request.ProtocolRequestAssignmentITOModel.metadata)),
			})
			.then(function (result) {
				const data = result.data;
				const oldProtocolRequestId =  vm.get('protocolRequestAssignmentData.protocolRequestId');
				if (data.success) {
					if(data.protocolRequestId === oldProtocolRequestId){
						v.fireEvent('datachanged');
						me.onClose();
					}else{
						v.fireEvent('protocolrequestchanged',data.protocolId,data.protocolRequestId,oldProtocolRequestId);
						me.onClose();
					}
				}else{
					BC.utils.MessageUtils.showWarning(data.message.text);
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onPromoCodeDataChange: function (el) {
		if (el.getData().length > 0) {
			this.getViewModel().set('promoCodeContainsData', true);
		} else {
			this.getViewModel().set('promoCodeContainsData', false);
		}
	},

	/**
	 * @param {Ext.data.Store} store
	 * @param {String} protocolRequestId
	 * @param {String} protocolTypeId
	 */
	loadPromoCodeStore: function (store, protocolRequestId, protocolTypeId) {
		if (Ext.isEmpty(protocolRequestId) || Ext.isEmpty(protocolTypeId)) {
			return;
		}

		const me = this,
			v = me.getView(),
			params = {
				protocolRequestId: protocolRequestId,
				protocolTypeId: protocolTypeId
			};

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'protocolRequest/readAvailablePromoCodeList.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				if (result.success && result.data) {
					store.loadRawData(result.data);
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {Ext.form.field.ComboBox} combo
	 * @param {PSAFS.modelGen.protocol.type.ProtocolTypeKeyValueOTOModel} record
	 */
	onProtocolTypeSelect: function (combo, record) {
		if (!combo.hasFocus) {
			return;
		}

		const v = this.getView(),
			vm = this.getViewModel();

		vm.getStore('promoCodeStore').removeAll();
		vm.getStore('searchPromoCodeStore').removeAll();
		vm.set('promoCodeContainsData',false);

		if(record){
			this.loadPromoCodeStore(vm.get('searchPromoCodeStore'),vm.get('protocolRequestAssignmentData.protocolRequestId'),record.getId());
			this.loadPromoCodeStore(vm.getStore('searchPromoCodeStore'), vm.get('protocolBaseData.validSince'), record.getId());
		}
		combo.up('bcFormPanel').validate();
	}
});