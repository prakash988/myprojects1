/**
 * Stock Planning Detail Dialog
 *
 * @author bretislav.kindl
 * @since 02.07.2021
 */
Ext.define('SDBP.view.admin.parameter.stock.detail.StockPlanningDetailDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.sdbpStockPlanningDetailDialog',

	mixins: [SDBP.component.admin.parameter.ProcessResponsePlanningParameterMixin],

	requires: [
		'BC.component.Button',
		'BC.component.form.CheckBox',
		'BC.component.form.DateField',
		'BC.component.form.NumberField',
		'BC.component.multiselector.MultiSelector',
		'BC.i18n',
		'BC.modelGen.KeyValueOTOModel',
		'BC.utils.BehaviorUtils',
		'Ext.form.FieldContainer',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'SDBP.EnumMetadata',
		'SDBP.component.MultiSelectorTreeSearch',
		'SDBP.i18n',
		'SDBP.view.admin.parameter.stock.detail.StockPlanningDetailDialogController',
		'SDBP.view.admin.parameter.stock.detail.StockPlanningDetailDialogViewModel'
	],

	uses: [
		'SDBP.modelGen.admin.planning.StockPlanningParameterDetailOTOModel',
		'SDBP.modelGen.customer.CustomerCategorySelectableTreeItemOTOModel',
		'SDBP.view.admin.parameter.stock.detail.StockPlanningHistoryDialog'
	],

	viewModel: { type: 'sdbpStockPlanningDetailDialogViewModel' },
	controller: /*  */ 'sdbpStockPlanningDetailDialogController',


	lazyItems: [
		{ xtype: 'sdbpStockHistoryDialog', lazyConfigName: 'stockHistoryDialog' }
	],

	closable: false,
	modal: true,
	width: 600,
	modeHolder: true,
	scrollable: true,
	bind: {
		mode: '{dialogMode}',
		title: SDBP.i18n.text.view.admin.parameter.stock.StockPlanningDetailDialog.TITLE + '{dialogDetailRecord.stockPlanningParameterCode}'
	},

	planningParameterDefinitionType: SDBP.EnumMetadata.planning.parameter.PlanningParameterDefinitionType.constants.STOCK.name,

	form: {
		xtype: 'bcFormPanel',
		bindToRecord: 'dialogDetailRecord',
		markEditableFields: true,
		bind: {
			fieldDescriptorList: '{dialogDetailRecord.fieldDescriptorList}'
		},
		buttons: [
			BC.component.Button.createButtonDelete({
				handler: 'onStockDialogDelete',
				bind: {
					permissionLevel: '{dialogDetailRecord.' + SDBP.modelGen.admin.planning.StockPlanningParameterDetailOTOModel.metadata.stockPlanningParameterDeletionPermissionLevel.name + '}'
				}
			}),
			'->',
			BC.component.Button.createButtonCopy({
				handler: 'onBtnCopy',
				text: SDBP.i18n.text.BASELINEBUDGETBROWSETAB_BTN_COPY_BUDGETRAHMEN_KOPIEREN,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
				bind: {
					permissionLevel: '{dialogDetailRecord.' + SDBP.modelGen.admin.planning.StockPlanningParameterDetailOTOModel.metadata.stockPlanningParameterCreationPermissionLevel.name + '}'
				}
			}),
			BC.component.Button.createButtonDetail({
				handler: 'onStockHistory',
				iconCls: 'btn-icon-history',
				text: SDBP.i18n.text.view.admin.parameter.stock.detail.StockPlanningDetailDialog.button.HISTORY,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
			}),
			BC.component.Button.createButtonEdit({
				handler: 'onDialogEdit',
				bind: {
					permissionLevel: '{dialogDetailRecord.' + SDBP.modelGen.admin.planning.StockPlanningParameterDetailOTOModel.metadata.stockPlanningParameterModificationPermissionLevel.name + '}'
				}
			}),
			BC.component.Button.createButtonSave({
				handler: 'onDialogSave',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
				disabled: true,
				formBind: true
			}),
			BC.component.Button.createButtonCancel({
				handler: 'onDialogCancel',
				hidden: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly
			}),
			BC.component.Button.createButtonClose({
				handler: 'onDialogClose',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForEditOnly
			})
		],
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		defaults: {
			margin: '5 0 0 0',
			labelWidth: 130
		},
		items: [
			{
				xtype: 'fieldcontainer',
				fieldLabel: SDBP.i18n.text.view.admin.parameter.stock.detail.StockPlanningDetailDialog.field.CUSTOMERCATEGORYLIST,
				//metadata: SDBP.modelGen.admin.planning.StockPlanningParameterDetailOTOModel.metadata.customerCategoryList,
				labelStyle: 'vertical-align: top; padding-top: 9px;',
				items: [
					{
						xtype: 'bcMultiSelector',
						fieldName: 'text',
						emptyText: BC.i18n.text.common.msg.noDataAvailableInGrid.TEXT,
						flex: 1,
						maxHeight: 250,
						allowBlank: false,
						reference: 'stockCustomerCategoryMultiSelector',
						selectToolConfig: BC.component.Button.createButtonChoose({
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
							formLine: true,
							bind: {
								permissionLevel: '{dialogDetailRecord.' + SDBP.modelGen.admin.planning.StockPlanningParameterDetailOTOModel.metadata.customerCategoryListFieldPermissionLevel.name + '}'
							},
							handler: function () {
								this.lookupController().onShowSearchCustomerCategory(this);
							}
						}),
						convertSearchRecord: function (searchRec) {
							let data = {
								id: searchRec.getId(),
								text: searchRec.get('customerCategoryName')
							};
							return this.getStore().getModel().create(data);
						},
						search: {
							xtype: 'sdbpMultiSelectorTreeSearch',
							field: SDBP.modelGen.customer.CustomerCategorySelectableTreeItemOTOModel.metadata.customerCategoryName.name,
							width: 370,
							bind: {
								store: '{customerCategorySearchStore}'
							}
						},
						bind: {
							store: '{customerCategoryStore}'
						}
					}
				]
			},
			{
				xtype: 'fieldcontainer',
				fieldLabel: SDBP.i18n.text.view.admin.parameter.stock.detail.StockPlanningDetailDialog.field.CARMODELLIST,
				labelStyle: 'vertical-align: top; padding-top: 9px;',
				allowBlank: false,
				margin: '3 0',
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
				items: [
					{
						xtype: 'bcMultiSelector',
						metadata: SDBP.modelGen.admin.planning.StockPlanningParameterDetailOTOModel.metadata.carModelList,
						fieldName: BC.modelGen.KeyValueOTOModel.metadata.text.name,
						selectToolConfig: BC.component.Button.createButtonChoose({
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
							bind: {
								permissionLevel: '{dialogDetailRecord.' + SDBP.modelGen.admin.planning.StockPlanningParameterDetailOTOModel.metadata.carModelListFieldPermissionLevel.name + '}'
							},
							formLine: true,
							handler: function (button) {
								button.up('bcMultiSelector').onShowSearch.call(button.up('bcMultiSelector'));
								button.lookupController().getStore('carListSearchStore').reload();
							}
						}),
						search: {
							field: BC.modelGen.KeyValueOTOModel.metadata.text.name,
							bind: {
								store: '{carListSearchStore}'
							}
						},
						bind: {
							store: '{carListStore}'
						},
						allowBlank: false,
						height: 150,
					}]
			},
			{
				xtype: 'bcNumberField',
				metadata: SDBP.modelGen.admin.planning.StockPlanningParameterDetailOTOModel.metadata.stockInDays,
				fieldLabel: SDBP.i18n.text.view.admin.parameter.stock.detail.StockPlanningDetailDialog.field.STOCKINDAYS,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
			},
			{
				xtype: 'bcDateField',
				fieldLabel: SDBP.i18n.text.view.admin.parameter.stock.detail.StockPlanningDetailDialog.field.VALIDSINCE,
				metadata: SDBP.modelGen.admin.planning.StockPlanningParameterDetailOTOModel.metadata.validSince,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				bind: {
					maxValue: '{dialogDetailRecord.validUntil}',
					permissionLevel: '{dialogDetailRecord.' + SDBP.modelGen.admin.planning.StockPlanningParameterDetailOTOModel.metadata.validSinceFieldPermissionLevel.name + '}'
				}
			},
			{
				xtype: 'bcDateField',
				fieldLabel: SDBP.i18n.text.view.admin.parameter.stock.detail.StockPlanningDetailDialog.field.VALIDUNTIL,
				metadata: SDBP.modelGen.admin.planning.StockPlanningParameterDetailOTOModel.metadata.validUntil,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				bind: {
					minValue: '{dialogDetailRecord.validSince}',
					permissionLevel: '{dialogDetailRecord.' + SDBP.modelGen.admin.planning.StockPlanningParameterDetailOTOModel.metadata.validUntilFieldPermissionLevel.name + '}'
				}
			},
			{
				xtype: 'bcCheckBox',
				fieldLabel: SDBP.i18n.text.view.admin.parameter.stock.detail.StockPlanningDetailDialog.field.ACTIVE,
				metadata: SDBP.modelGen.admin.planning.StockPlanningParameterDetailOTOModel.metadata.active,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				bind: {
					permissionLevel: '{dialogDetailRecord.' + SDBP.modelGen.admin.planning.StockPlanningParameterDetailOTOModel.metadata.activeFieldPermissionLevel.name + '}'
				}
			}
		]
	},

	/**
	 *
	 * @param {String} mode - item of BC.utils.BehaviorUtils.modes
	 * @param {String} [stockPlanningParameterId]
	 */
	initDialog: function (mode, stockPlanningParameterId = null) {
		const vm = this.lookupViewModel();
		vm.set('dialogMode', mode);
		vm.set('stockPlanningParameterId', stockPlanningParameterId);
		this.getController().onRefresh();
		this.show();
	}
});
