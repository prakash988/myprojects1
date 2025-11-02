/**
 * Implementation of slot machine layout subtab controller
 *
 * @author adam.dressler
 * @since 02.11.2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.layout.SlotMachineLayoutSubTabController', {
	extend: 'BC.view.panel.SlaveTabController',
	alias: 'controller.sdscSlotMachineLayoutSubTabController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePanelLayoutDefinitionDataITOModel'
	],

	onRefresh: function () {
		var me = this,
			vm = this.getViewModel(),
			imageList = this.lookupReference('imageList'),
			v = this.getView(),
			params = {
				slotMachinePeriodId: vm.get('slotMachinePeriodId')
			};

		imageList.removeAll(false);

		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'slotMachineConfig/readSlotMachinePanelLayoutDefinitionData.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(
				function (result) {
					/** @type{SDSC.lottery.slotmachine.config.SlotMachinePanelLayoutDefinitionDataOTO} data */
					var data = result.data;
					if (result.success && data) {
						if (imageList.items.items.length === 0) {
							data.slotMachineImageList.forEach(function (image) {
								me.addField(image);
							});
						}

						imageList.update();
						vm.set('layoutData', data);
					}
				}
			)
			.always(function () {
				v.setLoading(false);
			});
	},

	/**
	 * @returns {SDSC.lottery.slotmachine.config.SlotMachinePanelLayoutDefinitionDataITO}
	 */
	createSlotMachinePanelLayoutDefinitionDataITO: function () {
		var vm = this.getViewModel(),
			itoMetadata = SDSC.modelGen.lottery.slotmachine.config.SlotMachinePanelLayoutDefinitionDataITOModel.metadata,

			/** @type {SDSC.lottery.slotmachine.config.SlotMachinePanelLayoutDefinitionDataITO} */
			params = BC.utils.RecordUtils.getByTOMetadata(vm.get('layoutData'), itoMetadata),
			imageList = this.lookupReference('imageList'),
			slotMachineImageList = [];

		imageList.items.items.forEach(function (imageListItem) {
			imageListItem = imageListItem.getValue();
			if (imageListItem.id && imageListItem.title) {
				/** @type {SDSC.lottery.slotmachine.config.SlotMachineImageITO} */
				var slotMachineImageItem = {};
				slotMachineImageItem.imageId = imageListItem.id || null;
				slotMachineImageItem.slotMachineImageId = imageListItem.slotMachineImageId || null;
				slotMachineImageItem.title = imageListItem.title;
				slotMachineImageList.push(slotMachineImageItem);
			}
		});

		params.slotMachineBoxBackgroundImageId = vm.get('layoutData.slotMachineBoxBackgroundImage.id') || vm.get('layoutData.slotMachineBoxBackgroundImage.id');
		params.slotMachinePanelBackgroundImageId = vm.get('layoutData.slotMachinePanelBackgroundImage.id') || vm.get('layoutData.slotMachinePanelBackgroundImage.slotMachineImageId');
		params.leverAnimationId = vm.get('layoutData.leverAnimation.id');
		params.leverImageId = vm.get('layoutData.leverImage.id');
		params.slotMachineImageList = slotMachineImageList;

		return params
	},

	onSave: function () {
		if (!this.getView().child('form').isValid()) {
			BC.utils.MessageUtils.showFormIsInvalid();
			return;
		}

		var me = this,
			vm = this.getViewModel(),
			v = me.getView(),
			imageList = this.lookupReference('imageList'),
			params = { slotMachinePanelLayoutDefinition: me.createSlotMachinePanelLayoutDefinitionDataITO() };

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'slotMachineConfig/modifySlotMachinePanelLayoutDefinitionData.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				if (result.success) {
					imageList.removeAll(false);
					vm.set('periodRulesMode', BC.utils.BehaviorUtils.modes.view);
				}
			})
			.always(function () {
				v.setLoading(false);
			})
			.done();
	},

	onAddField: function () {
		this.addField(this.getViewModel().get('layoutData.defaultSlotMachineImage'));
	},

	addField: function (value) {
		var imageList = this.lookupReference('imageList'),
			config = {
				xtype: this.getView().lookupReference('imageList').getImageListItem().xtype,
				name: null
			},
			imageBox = Ext.create(config);

		// make a "hard" copy of value object to make sure that newly created items will not be influenced by the old ones
		imageBox.setValue(JSON.parse(JSON.stringify(value)));
		imageBox.setFieldLabel('#' + (imageList.items.items.length + 1));
		imageBox.setMode(this.getView().getMode());
		imageList.add(imageBox);
		this.getView().child('form').validate();
	},

	onCancel: function () {
		this.getViewModel().set('periodRulesMode', BC.utils.BehaviorUtils.modes.view);
	},

	onEdit: function () {
		this.getViewModel().set('periodRulesMode', BC.utils.BehaviorUtils.modes.edit);
	}
});