/**
 * BonusExclusionCondition
 *
 * @author petr.darbujan
 * @since 18.08.2021
 */
Ext.define('PSAFS.component.bonus.detail.exclusions.BonusExclusionCondition', {
	extend: 'Ext.form.FieldSet',
	alias: 'widget.psafsBonusExclusionCondition',

	mixins: ['BC.mixin.BindToRecordMixin'],

	requires: [
		'BC.component.form.DateField',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.form.TextField',
		'BC.component.grid.GridPanel',
		'BC.component.grid.plugin.CellEditingPlugin',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'Ext.container.Container',
		'Ext.grid.column.Widget',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.bonus.exclusions.BonusExclusionConditionItemOTOModel',
		'PSAFS.modelGen.bonus.exclusions.BonusExclusionListConditionOTOModel',
		'PSAFS.modelGen.bonus.exclusions.CustomerExclusionItemOTOModel'
	],

	uses: [
		'BC.EnumMetadata',
		'BC.data.GridStore',
		'BC.utils.RecordUtils',
		'Ext.data.proxy.Memory',
		'PSAFS.modelGen.bonus.exclusions.BonusExclusionsDataOTOModel',
		'PSAFS.modelGen.bonus.exclusions.CarModelExclusionItemOTOModel',
		'PSAFS.modelGen.bonus.exclusions.CarUtilizationExclusionConditionOTOModel',
		'PSAFS.modelGen.bonus.exclusions.CustomerSubsidiaryExclusionItemOTOModel',
		'PSAFS.modelGen.bonus.exclusions.LeaserExclusionItemOTOModel'
	],

	config: {
		/**
		 * @cfg {String} exclusionConditionType - an item of @link {PSAFS.EnumMetadata.bonus.BonusExclusionConditionType}
		 */
		exclusionConditionType: null,

		/**
		 * @cfg {PSAFS.bonus.exclusions.CustomerSubsidiaryExclusionConditionOTO | PSAFS.bonus.exclusions.CarModelExclusionConditionOTO | PSAFS.bonus.exclusions.LeaserExclusionConditionOTO} bonusExclusionCondition
		 */
		bonusExclusionCondition: null
	},

	hidden: true,  //the visibility is driven via permissionLevel


	initComponent: function () {


		let gridTitle,
			columns,
			gridDataModel;

		const conditionItemMetadata = PSAFS.modelGen.bonus.exclusions.BonusExclusionConditionItemOTOModel.metadata,
			getCol = BC.utils.ClassicGridUtils.getColumnByType,
			me = this;


		if (this.exclusionConditionType === PSAFS.EnumMetadata.bonus.BonusExclusionConditionType.constants.CAR_MODEL.name) {
			this.title = PSAFS.i18n.text.component.bonus.detail.exclusions.BonusExclusionCondition.CAR_MODEL_EXCLUSION;
			gridTitle = PSAFS.i18n.text.component.bonus.detail.exclusions.BonusExclusionCondition.CAR_MODEL_EXCLUSION_TEXT;
			this.bindToRecord += '.' + PSAFS.modelGen.bonus.exclusions.BonusExclusionsDataOTOModel.metadata.carModelExclusionCondition.name;
			gridDataModel = PSAFS.modelGen.bonus.exclusions.CarModelExclusionItemOTOModel;
			columns = [
				getCol({
					text: PSAFS.i18n.text.component.bonus.detail.exclusions.BonusExclusionCondition.grid.column.CARMODELCODE,
					metadata: PSAFS.modelGen.bonus.exclusions.CarModelExclusionItemOTOModel.metadata.carModelCode,
					cellTooltip: true
				}),
				getCol({
					text: PSAFS.i18n.text.component.bonus.detail.exclusions.BonusExclusionCondition.grid.column.CARMODELNAME,
					metadata: PSAFS.modelGen.bonus.exclusions.CarModelExclusionItemOTOModel.metadata.carModelName,
					cellTooltip: true,
					width: 280
				})
			];
		} else if (this.exclusionConditionType === PSAFS.EnumMetadata.bonus.BonusExclusionConditionType.constants.CUSTOMER_SUBSIDIARY.name) {
			this.title = PSAFS.i18n.text.component.bonus.detail.exclusions.BonusExclusionCondition.CUSTOMER_SUBSIDIARY_EXCLUSION;
			gridTitle = PSAFS.i18n.text.component.bonus.detail.exclusions.BonusExclusionCondition.CUSTOMER_SUBSIDIARY_EXCLUSION_TEXT;
			this.bindToRecord += '.' + PSAFS.modelGen.bonus.exclusions.BonusExclusionsDataOTOModel.metadata.customerSubsidiaryExclusionCondition.name;
			gridDataModel = PSAFS.modelGen.bonus.exclusions.CustomerSubsidiaryExclusionItemOTOModel;
			columns = [
				getCol({
					text: PSAFS.i18n.text.component.bonus.detail.exclusions.BonusExclusionCondition.grid.column.CUSTOMERCODE,
					metadata: PSAFS.modelGen.bonus.exclusions.CustomerSubsidiaryExclusionItemOTOModel.metadata.customerCode,
					cellTooltip: true
				}),
				getCol({
					text: PSAFS.i18n.text.component.bonus.detail.exclusions.BonusExclusionCondition.grid.column.CUSTOMERNATIONALIDENT,
					metadata: PSAFS.modelGen.bonus.exclusions.CustomerSubsidiaryExclusionItemOTOModel.metadata.customerNationalIdent,
					cellTooltip: true
				}),
				getCol({
					text: PSAFS.i18n.text.component.bonus.detail.exclusions.BonusExclusionCondition.grid.column.CUSTOMERLEGALNAME,
					metadata: PSAFS.modelGen.bonus.exclusions.CustomerSubsidiaryExclusionItemOTOModel.metadata.customerLegalName,
					cellTooltip: true,
					width: 250
				})
				// getCol({
				// 	text: PSAFS.i18n.text.component.bonus.detail.exclusions.BonusExclusionCondition.grid.column.XXX,
				// 	metadata: PSAFS.modelGen.bonus.exclusions.CustomerSubsidiaryExclusionItemOTOModel.metadata.,
				// 	cellTooltip: true
				// })

			];
		} else if (this.exclusionConditionType === PSAFS.EnumMetadata.bonus.BonusExclusionConditionType.constants.LEASER.name) {
			this.title = PSAFS.i18n.text.component.bonus.detail.exclusions.BonusExclusionCondition.LEASER_EXCLUSION;
			gridTitle = PSAFS.i18n.text.component.bonus.detail.exclusions.BonusExclusionCondition.LEASER_EXCLUSION_TEXT;
			this.bindToRecord += '.' + PSAFS.modelGen.bonus.exclusions.BonusExclusionsDataOTOModel.metadata.leaserExclusionCondition.name;
			gridDataModel = PSAFS.modelGen.bonus.exclusions.LeaserExclusionItemOTOModel;
			columns = [
				getCol({
					text: PSAFS.i18n.text.component.bonus.detail.exclusions.BonusExclusionCondition.grid.column.CUSTOMERNATIONALIDENT,
					metadata: PSAFS.modelGen.bonus.exclusions.LeaserExclusionItemOTOModel.metadata.customerNationalIdent,
					cellTooltip: true
				}),
				getCol({
					text: PSAFS.i18n.text.component.bonus.detail.exclusions.BonusExclusionCondition.grid.column.CUSTOMERLEGALNAME,
					metadata: PSAFS.modelGen.bonus.exclusions.LeaserExclusionItemOTOModel.metadata.customerLegalName,
					cellTooltip: true,
					width: 250
				})
			];
		} else if (this.exclusionConditionType === PSAFS.EnumMetadata.bonus.BonusExclusionConditionType.constants.CUSTOMER.name) {
			this.title = PSAFS.i18n.text.component.bonus.detail.exclusions.BonusExclusionCondition.CUSTOMER_EXCLUSION;
			gridTitle = PSAFS.i18n.text.component.bonus.detail.exclusions.BonusExclusionCondition.CUSTOMER_EXCLUSION_TEXT;
			this.bindToRecord += '.' + PSAFS.modelGen.bonus.exclusions.BonusExclusionsDataOTOModel.metadata.customerExclusionCondition.name;
			gridDataModel = PSAFS.modelGen.bonus.exclusions.CustomerExclusionItemOTOModel;
			columns = [
				getCol({
					text: PSAFS.i18n.text.component.bonus.detail.exclusions.BonusExclusionCondition.grid.column.CUSTOMERNATIONALIDENT,
					metadata: PSAFS.modelGen.bonus.exclusions.CustomerExclusionItemOTOModel.metadata.customerNationalIdent,
					cellTooltip: true
				}),
				getCol({
					text: PSAFS.i18n.text.component.bonus.detail.exclusions.BonusExclusionCondition.grid.column.CUSTOMERLEGALNAME,
					metadata: PSAFS.modelGen.bonus.exclusions.CustomerExclusionItemOTOModel.metadata.customerLegalName,
					cellTooltip: true,
					width: 250
				})
			];
		}else { //PSAFS.EnumMetadata.bonus.BonusExclusionConditionType.constants.UTILIZATION.name
			this.title = PSAFS.i18n.text.component.bonus.detail.exclusions.BonusExclusionCondition.CAR_UTILIZATION_EXCLUSION;
			this.bindToRecord += '.' + PSAFS.modelGen.bonus.exclusions.BonusExclusionsDataOTOModel.metadata.carUtilizationExclusionCondition.name;
		}

		if (columns) {
			columns.push(getCol({
				text: PSAFS.i18n.text.component.bonus.detail.exclusions.BonusExclusionCondition.grid.column.EXCLUSIONDESCRIPTION,
				metadata: conditionItemMetadata.exclusionDescription,
				cellTooltip: true,
				renderer: function (value, metaData) {
					metaData.tdCls += ' bc-editable-cell';
					return value;
				},
				editor: {
					xtype: 'bcTextField',
					height: 22
				},
				// width: 210
				flex: 1
			}));
			columns.push(getCol({
				text: PSAFS.i18n.text.component.bonus.detail.exclusions.BonusExclusionCondition.grid.column.CREATEDBYUSERNAME,
				metadata: conditionItemMetadata.createdByUserName,
				cellTooltip: true
			}));
			columns.push(getCol({
				text: PSAFS.i18n.text.component.bonus.detail.exclusions.BonusExclusionCondition.grid.column.CREATEDAT,
				metadata: conditionItemMetadata.createdAt,
				cellTooltip: true,
				width: 90
			}));
			columns.push(getCol({
				text: PSAFS.i18n.text.component.bonus.detail.exclusions.BonusExclusionCondition.grid.column.CHANGEDBYUSERNAME,
				metadata: conditionItemMetadata.changedByUserName,
				cellTooltip: true
			}));
			columns.push(getCol({
				text: PSAFS.i18n.text.component.bonus.detail.exclusions.BonusExclusionCondition.grid.column.CHANGEDAT,
				metadata: conditionItemMetadata.changedAt,
				cellTooltip: true,
				width: 90
			}));
			columns.push({
				xtype: 'widgetcolumn',
				formLine: true,
				widget: {
					xtype: 'container',
					bind: {
						hidden: '{bonusExclusionConditionItemHide}',
						disabled: '{!record}'  //This binding must be here otherwise button's binding will not work
					},
					items: [
						PSAFS.component.Button.createButtonDelete({
							tooltip: PSAFS.i18n.text.component.bonus.detail.exclusions.BonusExclusionCondition.grid.column.DELETE_BUTTON,
							formLine: true,
							text: '',
							listeners: {
								buffer: 1, // A small buffer is added so that record get added to the event
								click: 'onBonusExclusionConditionItemDeleteClick'
							},
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
							bind: {
								permissionLevel: '{record.exclusionItemRemovalPermissionLevel}'
							}
						})
					]
				},
				width: 40
			});
		}

		const fields = [];

		if (this.exclusionConditionType === PSAFS.EnumMetadata.bonus.BonusExclusionConditionType.constants.UTILIZATION.name) {
			fields.push(
				{
					xtype: 'bcLocalizedEnumCombo',
					fieldLabel: PSAFS.i18n.text.component.bonus.detail.exclusions.BonusExclusionCondition.field.CARUTILIZATIONTYPE,
					metadata: PSAFS.modelGen.bonus.exclusions.CarUtilizationExclusionConditionOTOModel.metadata.carUtilizationType,
					enumName: PSAFS.EnumMetadata.car.CarUtilizationType.systemName,
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
					allowBlank: true,
					addEmptyValue: true,
					permissionLevel: PSAFS.modelGen.bonus.exclusions.BonusExclusionListConditionOTOModel.metadata.bonusExclusionConditionPermissionLevel,
					listeners: {
						change: this.onFormFieldChange
					}
				}
			);
		}

		fields.push(
			{
				xtype: 'bcLocalizedEnumCombo',
				fieldLabel: PSAFS.i18n.text.component.bonus.detail.exclusions.BonusExclusionCondition.field.EXCLUSIONTYPE,
				metadata: PSAFS.modelGen.bonus.exclusions.BonusExclusionListConditionOTOModel.metadata.exclusionType,
				enumName: PSAFS.EnumMetadata.bonus.BonusExclusionType.systemName,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				allowBlank: true,
				addEmptyValue: true,
				permissionLevel: PSAFS.modelGen.bonus.exclusions.BonusExclusionListConditionOTOModel.metadata.bonusExclusionConditionPermissionLevel,
				listeners: {
					change: this.onFormFieldChange
				}
			},
			{
				xtype: 'bcDateField',
				fieldLabel: PSAFS.i18n.text.component.bonus.detail.exclusions.BonusExclusionCondition.field.VALIDSINCE,
				metadata: PSAFS.modelGen.bonus.exclusions.BonusExclusionListConditionOTOModel.metadata.validSince,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				allowBlank: true,
				permissionLevel: PSAFS.modelGen.bonus.exclusions.BonusExclusionListConditionOTOModel.metadata.bonusExclusionConditionPermissionLevel,
				bind: {
					maxValue: '{' + this.bindToRecord + '.' + PSAFS.modelGen.bonus.exclusions.BonusExclusionListConditionOTOModel.metadata.validUntil.name + '}',
				},
				listeners: {
					change: this.onFormFieldChange
				}
			},
			{
				xtype: 'bcDateField',
				fieldLabel: PSAFS.i18n.text.component.bonus.detail.exclusions.BonusExclusionCondition.field.VALIDUNTIL,
				metadata: PSAFS.modelGen.bonus.exclusions.BonusExclusionListConditionOTOModel.metadata.validUntil,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				allowBlank: true,
				permissionLevel: PSAFS.modelGen.bonus.exclusions.BonusExclusionListConditionOTOModel.metadata.bonusExclusionConditionPermissionLevel,
				bind: {
					minValue: '{' + this.bindToRecord + '.' + PSAFS.modelGen.bonus.exclusions.BonusExclusionListConditionOTOModel.metadata.validSince.name + '}',
				},
				listeners: {
					change: this.onFormFieldChange
				}
			},
			{
				xtype: 'component',
				name: 'gridTitle',
				cls: 'x-form-item-label-default',
				html: gridTitle,
				margin: '6 0 0 0'
			}
		);

		if (this.exclusionConditionType !== PSAFS.EnumMetadata.bonus.BonusExclusionConditionType.constants.UTILIZATION.name) {
			fields.push({
				xtype: 'bcGridPanel',
				minHeight: 100,
				maxHeight: 250,
				//width: 1142,
				width: 1200,
				columns: columns,
				style: {
					border: '1px solid LightGray'
				},
				store: {
					type: 'bcGridStore',
					model: gridDataModel,
					proxy: {
						type: 'memory'
					}
				},
				plugins: [{
					ptype: 'bcCellEditingPlugin',
					clicksToEdit: 1,
					listeners: {
						//beforeedit: 'onBeforeBonusCarModelCellEdit'
						beforeedit: function (editor, e) {
							const bonusExclusionCondition = this.grid.up('psafsBonusExclusionCondition');

							if (bonusExclusionCondition.mode === BC.utils.BehaviorUtils.modes.view) {
								return false;
							}
							if (e.column.dataIndex === PSAFS.modelGen.bonus.exclusions.BonusExclusionConditionItemOTOModel.metadata.exclusionDescription.name) {
								return true;
							}
						}
					}
				}],
				scrollable: true,
				tbar: [
					PSAFS.component.Button.createButtonNew({
						text: undefined,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
						handler: function (button) {
							let fieldset = button.up('fieldset'),
								form = button.up('bcFormPanel'),
								dialog = this.lookupController().getView().getBonusExclusionsNewDialog(),
								vm = button.lookupViewModel(),
								store = fieldset.down('bcGridPanel').getStore();

							dialog.dialogType = fieldset.exclusionConditionType;
							vm.set('excludedIdList', BC.utils.RecordUtils.idsOf(store.getRange()));


							let fnct = function () {
								let url = '',
									exclusionId = '',
									params = {
										bonusId: vm.get('bonusId'),
										description: vm.get('exclusionDescription')
									};

								switch (dialog.dialogType) {
									case PSAFS.EnumMetadata.bonus.BonusExclusionConditionType.constants.CUSTOMER_SUBSIDIARY.name:
										url = 'bonus/readCustomerSubsidiaryExclusionItemForNewExclusion.json';
										exclusionId = PSAFS.modelGen.bonus.exclusions.CustomerSubsidiaryExclusionItemOTOModel.metadata.customerId.name;
										break;
									case PSAFS.EnumMetadata.bonus.BonusExclusionConditionType.constants.CAR_MODEL.name:
										url = 'bonus/readCarModelExclusionItemForNewExclusion.json';
										exclusionId = PSAFS.modelGen.bonus.exclusions.CarModelExclusionItemOTOModel.metadata.carModelId.name;
										break;
									case PSAFS.EnumMetadata.bonus.BonusExclusionConditionType.constants.LEASER.name:
										url = 'bonus/readLeaserExclusionItemForNewExclusion.json';
										exclusionId = PSAFS.modelGen.bonus.exclusions.LeaserExclusionItemOTOModel.metadata.leaserId.name;
										break;
									case PSAFS.EnumMetadata.bonus.BonusExclusionConditionType.constants.CUSTOMER.name:
										url = 'bonus/readCustomerExclusionItemForNewExclusion.json';
										exclusionId = PSAFS.modelGen.bonus.exclusions.CustomerExclusionItemOTOModel.metadata.customerId.name;
										break;
								}

								params[exclusionId] = vm.get('selectedExclusion.id');

								form.setLoading();
								BC.utils.RequestUtils
									.ajax({
										url: url,
										params: BC.utils.RequestUtils.encodeRequestParams(params),
										tContext: vm.get('tContext')
									})
									.then(function (result) {
										const data = result.data;
										if (result.success) {
											if (store.findExact(exclusionId, result.data[exclusionId]) === -1) {
												store.add(data);
											}
											me.onGridChange();
											dialog.hide();
										}
									})
									.always(() => {
										form.setLoading(false);
									})
									.done();
							};

							dialog.on({
								addExclusion: fnct,
								hide: function () {
									dialog.un({
										addExclusion: fnct
									})
								}
							});

							dialog.dialogInit();
							dialog.show();
						},
						hidden: true,
						bind: {
							permissionLevel: '{' + this.bindToRecord + '.exclusionItemAddingPermissionLevel}'
						}
					})
				]
			});
			fields.push({
				xtype: 'component',
				name: 'gridMsg',
				hidden: true,
				style: {
					color: 'red'
				},
				html: PSAFS.i18n.text.component.bonus.detail.exclusions.BonusExclusionCondition.GRIDMSG,
			});
		}

		this.items = fields;

		this.callParent();
	},

	hasSubmitValues: false,

	onFormFieldChange: function () {
		const psafsBonusExclusionCondition = this.up('psafsBonusExclusionCondition'),
			formFields = psafsBonusExclusionCondition.query('[isFormField=true]'),
			gridMsg = psafsBonusExclusionCondition.down('[name=gridMsg]'),
			form = psafsBonusExclusionCondition.up('form'),
			mode = form.lookupViewModel().get('subTabMode'),
			bcGridPanel = psafsBonusExclusionCondition.down('bcGridPanel');
		let hasValue = false,
			allHaveValue = true;
		for (let i = 0; i < formFields.length; i++) {
			if (formFields[i].getValue()) {
				hasValue = true;
				// break;
			} else {
				allHaveValue = false;
			}
		}
		for (let i = 0; i < formFields.length; i++) {
			formFields[i].setAllowBlank(!hasValue);
		}
		psafsBonusExclusionCondition.hasSubmitValues = allHaveValue;
		if (gridMsg) {
			gridMsg.setHidden((mode === BC.utils.BehaviorUtils.modes.view) || allHaveValue && (bcGridPanel.getStore().getCount()));
		}
		form.isValid();
	},

	onGridChange: function () {
		const me = this,
			formFields = me.query('[isFormField=true]'),
			gridMsg = me.query('[name=gridMsg]')[0],
			form = me.up('form'),
			mode = form.lookupViewModel().get('subTabMode'),
			bcGridPanel = me.down('bcGridPanel');
		let hasValue = false,
			allHaveValue = true;
		if(typeof gridMsg === 'undefined'){
			return;
		}
		for (let i = 0; i < formFields.length; i++) {
			if (formFields[i].getValue()) {
				hasValue = true;
				// break;
			} else {
				allHaveValue = false;
			}
		}
		for (let i = 0; i < formFields.length; i++) {
			formFields[i].setAllowBlank(!hasValue);
		}
		me.hasSubmitValues = allHaveValue;
		gridMsg.setHidden((mode === BC.utils.BehaviorUtils.modes.view) || allHaveValue && (bcGridPanel.getStore().getCount()));
		form.isValid();
	},

	isValid: function () {
		const isValid = ((this.hasSubmitValues && this.getGridStore().count()) || (!this.hasSubmitValues && !this.getGridStore().count())),
			gridMsg = this.down('[name=gridMsg]');

		if (this.hasSubmitValues && !this.getGridStore().count()) {
			gridMsg.setHtml('<span color="red">' + 'Grid list can not be empty' + '</span>');
		}
		if (!this.hasSubmitValues && this.getGridStore().count()) {
			gridMsg.setHtml('<span color="red">' + 'Grid list has to be empty' + '</span>');
		}

		gridMsg.setHidden(this.mode === 'view' || isValid);

		return isValid;
	},

	/**
	 *
	 * @param {PSAFS.bonus.exclusions.CustomerSubsidiaryExclusionConditionOTO | PSAFS.bonus.exclusions.CarModelExclusionConditionOTO | PSAFS.bonus.exclusions.LeaserExclusionConditionOTO} newValue
	 */
	updateBonusExclusionCondition: function (newValue) {
		(newValue && newValue.bonusExclusionConditionPermissionLevel === BC.EnumMetadata.permissionLevel.constants.HIDDEN.name)
			? this.setHidden(true)
			: this.setHidden(false);

		if (this.exclusionConditionType !== PSAFS.EnumMetadata.bonus.BonusExclusionConditionType.constants.UTILIZATION.name) {
			(newValue && !Ext.isEmpty(newValue.itemList))
				? this.getGridStore().loadRawData(newValue.itemList)
				: this.getGridStore().removeAll();
		}
	},

	getGridStore: function () {
		if (!this.__gridStore) {
			this.__gridStore = this.down('grid').getStore();
		}
		return this.__gridStore;
	}

});