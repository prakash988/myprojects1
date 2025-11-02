/**
 * CarModelSetDetailTabController
 *
 * @author Sreeraj Rajappan
 * @since 14-06-2018
 */
Ext.define('PSAFS.view.admin.model.CarModelSetDetailTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsCarModelSetDetailTabController',

	requires: [
		'BC.i18n',
		'BC.i18n.Localizator',
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'BC.utils.LinkUtils',
		'BC.utils.MessageUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.CarModelSetDetailOTOModel',
		'PSAFS.modelGen.admin.CarModelSetMemberItemOTOModel'
	],

	onRender: function () {
		var me = this,
			vm = me.getViewModel();

		// Make sure all the required formulae are evaluated first
		vm.notify();
		me.onRefresh();
	},

	onRefresh: function () {
		var me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			mode = vm.get('tabMode'),
			plugin = v.down('bcBrowseGridPanel').getView().getPlugin('gridviewdragdrop-car-model-list'),
			url = mode === BC.utils.BehaviorUtils.modes.create ? 'admin/readCarModelSetDetailForNew.json' : 'admin/readCarModelSetDetail.json',
			params = {
				carModelSetId: vm.get('carModelSetId'),
				mandantContext: vm.get('mandantContext')
			};

		v.setLoading();

		vm.set('isPositionChangeMode', false);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				/**
				 * @type{PSAFS.admin.CarModelSetDetailOTO} data
				 */
				var data = result.data;
				if (result.success && data) {

					BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
						var metaData = PSAFS.modelGen.admin.CarModelSetDetailOTOModel.metadata,
							carModelList = {};

						vm.set('carModelSetDetailData', data);

						if (data.carModelSetType && data.carModelSetType && data.carModelSetType.id === 'MANUAL') {
							vm.getStore('gridStore').setPageSize(0);
						}

						carModelList.data = data.carModelList;
						carModelList.totalCount = data.carModelList.length;

						vm.getStore('gridStore').getProxy().setData(carModelList);
						vm.getStore('gridStore').load();

						vm.set(metaData.carModelSetDeletionPermissionLevel.name, data.carModelSetDeletionPermissionLevel);
						vm.set(metaData.carModelSetModificationPermissionLevel.name, data.carModelSetModificationPermissionLevel);
						vm.set(metaData.carModelSetConditionTemplateGenerationPermissionLevel.name, data.carModelSetConditionTemplateGenerationPermissionLevel);
						vm.set(metaData.carModelSetCopyingPermissionLevel.name, data.carModelSetCopyingPermissionLevel);

						vm.notify();
					});
				}

				if (plugin) {
					if (mode === BC.utils.BehaviorUtils.modes.view) {
						plugin.dragZone.lock();
					} else {
						plugin.dragZone.unlock();
					}
				}

			}).always(v.setLoading.bind(v, false))
			.done();
	},

	carModelSetStoreDatachanged: function (store) {
		var me = this,
			vm = me.getViewModel(),
			storeItems = store.data.items,
			carModelIdList = [];

		for (var i = 0; i < storeItems.length; i++) {
			carModelIdList.push(storeItems[i].getId());
		}

		vm.set('carModelListLength', store.totalCount);
		vm.set('carModelIdList', carModelIdList);
		vm.set('isCarModelSetChanged', true);
	},

	onValidateLinkRender: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			validateResultBtn = v.lookupReference('validateResultBtn'),
			val = PSAFS.i18n.text.admin.model.field.label.VALIDATE_MSG,
			params = {};

		var validateLink = BC.utils.LinkUtils.generateLink(val, function () {

			params.mandantContext = vm.get('mandantContext');
			params.carModelIdList = vm.get('carModelIdList');

			BC.utils.RequestUtils
				.ajax({
					url: 'admin/validateCarModelSet.json',
					params: BC.utils.RequestUtils.encodeRequestParams(params),
					tContext: vm.get('tContext'),
					context: {
						mandantContext: vm.get('mandantContext')
					}
				})
				.then(function (result) {
						/**
						 * @type{PSAFS.admin.CarModelSetValidationResultOTO} data
						 */
						var data = result.data;

						if (result.success && data) {

							BC.utils.CommonUtils.doWithSuspendedLayouts(function () {

								if (data.valid) {
									validateResultBtn.setIconCls('fa fa-thumbs-up icon-green')
								} else {
									validateResultBtn.setIconCls('fa fa-thumbs-down icon-red');
									BC.utils.MessageUtils.showMsgBox(data.message);
									validateResultBtn.setTooltip(Ext.isObject(data.message) ? data.message.text : data.message);
								}

								vm.set('isCarModelSetChanged', false);
							});
						}
					}
				)
				.done();
		}, val);

		vm.set('validateLink', validateLink);
	},

	onCarModelNameDialogSave: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			dlg = v.getCarModelNameDialog(),
			gridStore = vm.getStore('gridStore'),
			sortOrder = gridStore.getCount() + 1,
			selectedCarModel = vm.get('selectedCarModel'),
			params = {};

		dlg.setLoading(true);

		params.carModelId = Ext.isObject(selectedCarModel) ? selectedCarModel.getId() : selectedCarModel;
		params.sortOrder = sortOrder;
		params.mandantContext = vm.get('mandantContext');

		BC.utils.RequestUtils.ajax({
			url: 'admin/readNewCarModelSetMember.json',
			tContext: vm.get('tContext'),
			params: BC.utils.RequestUtils.encodeRequestParams(params),
			context: {
				mandantContext: vm.get('mandantContext')
			}
		}).then(function (result) {
			if (result.success) {
				gridStore.insert(sortOrder, result.data);
				vm.set('isCarModelSetChanged', true);
			}
		}).done();

		dlg.setLoading(false);
		dlg.hide();
	},

	onCarModelNameDialogClose: function () {
		var me = this,
			v = me.getView(),
			dlg = v.getCarModelNameDialog();

		dlg.hide();
	},

	onAddNewRow: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			dlg = v.getCarModelNameDialog(),
			store = vm.getStore('carModelStore'),
			params = {};

		vm.set('selectedCarModel', null);
		dlg.down('bcKeyValueCombo').reset();
		params.excludedCarModelIdList = vm.get('carModelIdList');
		params.year = vm.get('carModelSetDetailData.year');

		if (store) {
			store.reload({
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			});
		}

		dlg.show();
	},

	onRemoveRow: function () {
		var me = this,
			vm = me.getViewModel(),
			gridStore = vm.getStore('gridStore'),
			selectedRecord = vm.get('selectedRecord');

		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (button) {
			if (button === 'yes') {
				gridStore.remove(selectedRecord);
			}
		});
	},

	onDelete: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			params = {};

		params.carModelSetId = vm.get('carModelSetId');
		params.mandantContext = vm.get('mandantContext');

		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (button) {
			if (button === 'yes') {
				v.setLoading(true);
				BC.utils.RequestUtils
					.ajax({
						url: 'admin/deleteCarModelSet.json',
						params: BC.utils.RequestUtils.encodeRequestParams(params),
						tContext: vm.get('tContext'),
						context: {
							mandantContext: vm.get('mandantContext')
						}
					})
					.then(function (result) {
						if (result.success) {

							BC.utils.CommonUtils.doWithSuspendedLayouts(function () {

								if (v.hasListener('datachanged')) {
									v.fireEvent('datachanged');
								}

								v.destroy();
							});
						}
					})
					.done();
			} else {
				v.setLoading(false);
			}
		});
	},

	onEdit: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			plugin = v.down('bcBrowseGridPanel').getView().getPlugin('gridviewdragdrop-car-model-list');

		vm.set('tabMode', BC.utils.BehaviorUtils.modes.edit);
		v.lookupReference('psafsDeleteBtn').setHidden(true); //temporary bug fix
		v.lookupReference('psafsEditBtn').setHidden(true); //temporary bug fix
		if (plugin) {
			plugin.dragZone.unlock();
		}
		vm.notify();
	},

	isFormValid: function (form) {
		var isValid = true,
			fields = form.getForm().getFields();

		fields.each(function (field) {
			if (!field.isHidden || (field.isHidden && !field.isHidden())) {
				isValid = isValid && field.isValid();
			}
		});

		return isValid;
	},

	onSave: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			mode = vm.get('tabMode'),
			form = v.down('bcFormPanel'),
			url = mode === BC.utils.BehaviorUtils.modes.create ? 'admin/createCarModelSet.json' : 'admin/modifyCarModelSet.json',
			params = me.createCarModelSetITO();

		if (!me.isFormValid(form)) {
			BC.utils.MessageUtils.showFormIsInvalid();
			return;
		}

		v.setLoading(true);
		params.mandantContext = vm.get('mandantContext');

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
					if (result.success) {

						if (v.hasListener('datachanged')) {
							v.fireEvent('datachanged');
						}

						if (mode === BC.utils.BehaviorUtils.modes.create) {
							var data = result.data;
							vm.set('carModelSetId', data.id);
						}
						vm.set('tabMode', BC.utils.BehaviorUtils.modes.view);
						vm.set('isPositionChangeMode', false);

						me.onRender();
					}
				}
			).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @return {PSAFS.admin.ChangedCarModelSetITO / PSAFS.admin.NewCarModelSetITO}
	 */
	createCarModelSetITO: function () {
		var me = this,
			vm = me.getViewModel(),
			mode = vm.get('tabMode'),
			gridStore = vm.getStore('gridStore'),
			// carModelIdList = me.getSimpleIdArray(gridStore),
			carModelsCollection = (gridStore.isFiltered())
				? gridStore.getData().getSource()
				: gridStore.getData(),
			/** @type {PSAFS.admin.CarModelSetDetailOTO} carModelSetDetailData */
			carModelSetDetailData = vm.get('carModelSetDetailData'),
			/** @type {PSAFS.admin.ChangedCarModelSetITO / PSAFS.admin.NewCarModelSetITO} params */
			params = {};
			carModelIdList = [];

		carModelsCollection.each(function (carModelRecord) {
			carModelIdList.push(carModelRecord.getId());
		});

		params.active = carModelSetDetailData.active;
		params.carModelSetId = vm.get('carModelSetId');
		params.carModelIdList = carModelIdList;
		params.carModelSetName = carModelSetDetailData.carModelSetName;
		params.year = carModelSetDetailData.year;
		params.description = carModelSetDetailData.description;

		if (mode !== BC.utils.BehaviorUtils.modes.create) {
			params.changeTimestamp = carModelSetDetailData.changeTimestamp;
		}

		return params;
	},

	onCancel: function () {
		var me = this,
			v = me.getView(),
			vm = this.getViewModel();

		Ext.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT, function (btn) {
			if (btn === 'yes') {

				if (vm.get('tabMode') === BC.utils.BehaviorUtils.modes.edit) {
					vm.set('tabMode', BC.utils.BehaviorUtils.modes.view);
					me.onRefresh();
				} else {
					v.destroy();
				}
			}
		});
	},

	carModelAttributeCellValueRenderer: function (val, metaData, record) {
		var data = record.getData(),
			dataIndex = metaData.column.dataIndex,
			fieldName = dataIndex.slice(0, -4),
			/**
			 * @type {PSAFS.admin.CarModelAttributeCellValueOTO} dataObj
			 */
			dataObj = data[fieldName];

		if (Ext.isObject(dataObj)) {
			if (dataObj.included) {
				return val;
			} else {
				return '<del>' + val + '</del>';
			}
		} else {
			return val;
		}
	},

	onYearSelect: function (c, record) {
		var me = this,
			vm = me.getViewModel(),
			val = record.getData(),
			year = Ext.isObject(val) ? val.text : val,
			store = vm.getStore('carModelStore');

		vm.set('carModelSetDetailData.year', year);

		if (store) {
			store.reload({
				params: {
					excludedCarModelIdList: vm.get('carModelIdList'),
					year: year
				}
			});
			vm.getStore('gridStore').removeAll();
		}
	},

	/**
	 *
	 * @param node - HTMLElement - The grid view node if any over which the cursor was positioned.
	 * @param data - The data object gathered at mousedown time by the cooperating Ext.dd.DragZone's getDragData method. It contains copy, view, ddel, item & records
	 * @param overModel - The Model over which the drop gesture took place
	 * @param dropPosition - "before" or "after" depending on whether the cursor is above or below the mid-line of the node.
	 * @param dropHandlers - This parameter allows the developer to control when the drop action takes place. It is useful if any asynchronous processing needs to be completed before performing the drop.
	 */
	onBeforeDrop: function (node, data, overModel, dropPosition, dropHandlers) {
		var me = this,
			vm = me.getViewModel(),
			mode = vm.get('tabMode');

		dropHandlers.wait = true;

		if (mode === BC.utils.BehaviorUtils.modes.view) {
			dropHandlers.cancelDrop();
		} else {
			dropHandlers.processDrop();
		}
	},

	onBtnDetail: function () {
		var vm = this.getViewModel(),
			selectedRecord = vm.get('selectedRecord'),
			/**
			 * @type {PSAFS.admin.CarModelItemOTO} data
			 */
			data = Ext.isEmpty(selectedRecord) ? selectedRecord : selectedRecord.getData(),
			carModelId = Ext.isObject(data) ? data.carModelId : null;

		this.onOpenCarModelDetailTab(BC.utils.BehaviorUtils.modes.view, carModelId);
	},

	onOpenCarModelDetailTab: function (mode, carModelId) {
		var v = this.getView(),
			vm = this.getViewModel();

		PSAFS.MainTabPanel.openTab(Ext.apply({
				viewModel: {
					data: {
						carModelId: carModelId,
						tabMode: mode,
						mandantContext: vm.get('mandantContext')
					}
				}
			},
			v.getCarModelDetailTabConfig())
		);
	},

	onContractConditionTemplateGen: function () {
		var v = this.getView(),
			vm = this.getViewModel(),
			dlg = v.getContractConditionGenDialog();

		dlg.carModelSetId = vm.get('carModelSetId');
		dlg.show();
	},

	onCopyCarModelSet: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel();

		PSAFS.MainTabPanel.openTab(Ext.apply({
				viewModel: {
					data: {
						carModelSetId: vm.get('carModelSetId'),
						tabMode: BC.utils.BehaviorUtils.modes.create,
						mandantContext: vm.get('mandantContext')
					}
				}
			}, v.getCarModelSetDetailTabConfig())
		);
	},

	onChangePosition: function () {
		var me = this;
		var vm = me.getViewModel();
		var grid = this.getView().down('bcBrowseGridPanel');
		var gridStore = vm.getStore('gridStore');

		Ext.Msg.confirm(
			PSAFS.i18n.text.admin.model.title.CHANGE_ORDERING,
			PSAFS.i18n.text.admin.model.text.CHANGE_POSITION,
			function (choice) {
				if (choice === 'yes') {
					BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
						vm.set('isPositionChangeMode', true);
						// gridStore.setSorters([]);
						gridStore.sort({ property: PSAFS.modelGen.admin.CarModelSetMemberItemOTOModel.metadata.sortOrder.name });
						gridStore.sorters.clear();
						gridStore.clearFilter(true);
					});
				}
			}
		);
	}
});
