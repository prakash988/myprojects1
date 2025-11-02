/**
 * ProtocolType Dialog Controller
 *
 * @author ilja.meleskevic
 * @since 28/08/2023
 */
Ext.define('PSAFS.view.protocol.scoringGroup.detail.baseData.protocolTypeDialog.ProtocolTypeDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsProtocolTypeDialogController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'PSAFS.modelGen.protocol.scoring.ScoringGroupProtocolTypeITOModel',
		'PSAFS.modelGen.protocol.scoring.ScoringGroupValidationAttributesITOModel'
	],

	onRender: function () {
		this.onRefresh();
	},

	onRefresh: function () {

		const v = this.getView();

		v.setLoading(true);

		const me = this,
			vm = this.getViewModel(),
			url = 'scoringGroup/readAvailableProtocolTypeList.json',
			scoringGroupBaseData = vm.get('scoringGroupBaseData');

		const params = BC.utils.RecordUtils.getByTOMetadata(scoringGroupBaseData, PSAFS.modelGen.protocol.scoring.ScoringGroupValidationAttributesITOModel.metadata);
		params.scoringGroupProtocolTypeList = me.getScoringGroupProtocolTypeListItoMetadata(PSAFS.modelGen.protocol.scoring.ScoringGroupProtocolTypeITOModel.metadata);

		BC.utils.RequestUtils.ajax({
			url: url,
			params: BC.utils.RequestUtils.encodeRequestParams(params)
		})
			.then(function (result) {
				/** @param {PSAFS.protocol.scoring.AvailableProtocolTypeItemOTO} data */
				const data = result.data;

				if (result.success) {
					vm.getStore('gridStore').loadData(data);
				}
			})
			.always(function () {
				v.setLoading(false);
			})
			.done();
	},

	/**
	 * @param {Ext.grid.column.Check} component
	 * @param {Number} rowIndex
	 * @param {Boolean} checked
	 * @param {Ext.data.Model} record
	 */
	onCheckChange: function (field, rowIndex, checked, record) {
		const me = this,
			v = this.getView(),
			vm = this.getViewModel(),
			selectedProtocolCollection = vm.get('selectedProtocolCollection');
		vm.set('selectedRecord', record);

		if (checked) {
			vm.set('buttonNextBehavior', BC.utils.BehaviorUtils.behaviors.ENABLED);
			selectedProtocolCollection.push(record);
		} else {
			vm.set('selectedProtocolCollection', []);
			vm.set('selectedRecord', null)
			selectedProtocolCollection.forEach((item) => {
				if (item !== record) {
					selectedProtocolCollection.push(item)
				}
			});
		}
	},

	/**
	 *
	 * @param metadata
	 * @returns {*[]}  scoringGroupProtocolTypeList
	 */
	getScoringGroupProtocolTypeListItoMetadata: function (metadata) {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			protocolTypeListStore = v.up().getViewModel().getStore('protocolTypeListStore');

		let paramList = [];

		if (!Ext.isEmpty(protocolTypeListStore.data.items)) {
			protocolTypeListStore.data.items.forEach((item, i) => {
				paramList.push(BC.utils.RecordUtils.getByTOMetadata(item.data, metadata));
			})
		}
		return paramList;
	},

	getProtocolBaseConditionIdList: function () {
		const selectedProtocolCollection = this.getViewModel().get('selectedProtocolCollection');

		let paramList = [];

		if (!Ext.isEmpty(selectedProtocolCollection)) {
			selectedProtocolCollection.forEach((item, i) => {
				paramList.push(item.data.protocolBaseConditionId);
			})
		}
		return paramList;
	},


	onNext: function () {
		const me = this,
			v = this.getView(),
			vm = this.getViewModel(),
			url = 'scoringGroup/addScoringGroupProtocolTypes.json',
			protocolTypeListStore = v.up().getViewModel().getStore('protocolTypeListStore'),
			scoringGroupBaseData = vm.get('scoringGroupBaseData');

		v.setLoading(true);

		const params = BC.utils.RecordUtils.getByTOMetadata(scoringGroupBaseData, PSAFS.modelGen.protocol.scoring.ScoringGroupValidationAttributesITOModel.metadata);
		params.scoringGroupProtocolTypeList = me.getScoringGroupProtocolTypeListItoMetadata(PSAFS.modelGen.protocol.scoring.ScoringGroupProtocolTypeITOModel.metadata);
		params.protocolBaseConditionIdList = me.getProtocolBaseConditionIdList();


		BC.utils.RequestUtils.ajax({
			url: url,
			params: BC.utils.RequestUtils.encodeRequestParams(params)
		})
			.then(function (result) {
				/**
				 * @type {PSAFS.protocol.scoring.ScoringGroupProtocolTypeModificationResultOTO} data
				 */
				const data = result.data;

				if (result.success) {
					let record = vm.get('scoringGroupBaseData');
					Ext.merge(record, data);
					vm.set('scoringGroupBaseData', record);
					protocolTypeListStore.loadData(record.protocolTypeList);
					vm.notify();
					if (!data.success) {
						BC.utils.MessageUtils.showMsgBox(data.message);
					}
					v.destroy();
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onCancel: function (component, e) {
		this.getView().destroy();
	}


});