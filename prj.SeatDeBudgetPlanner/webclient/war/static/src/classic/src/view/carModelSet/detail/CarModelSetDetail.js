/**
 * Car Model Set detail
 *
 * @author ilja.meleskevic
 * @since 25/07/2023
 */
Ext.define('SDBP.view.carModelSet.detail.CarModelSetDetail', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.sdbpCarModelSetDetail',

	requires: [
		'BC.component.form.CheckBox',
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.PrimitiveValueCombobox',
		'BC.component.multiselector.MultiSelectorField',
		'BC.utils.BehaviorUtils',
		'Ext.form.FieldSet',
		'Ext.grid.column.Column',
		'Ext.grid.plugin.DragDrop',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'SDBP.component.multiselector.MultiSelectorSearch.MultiSelectorTreeSearchCarModelSet',
		'SDBP.i18n',
		'SDBP.modelGen.admin.car.AvailableCarModelSetMemberItemOTOModel',
		'SDBP.modelGen.admin.car.CarModelSetDetailOTOModel',
		'SDBP.modelGen.admin.car.CarModelSetMemberItemOTOModel',
		'SDBP.view.carModelSet.detail.CarModelSetDetailController',
		'SDBP.view.carModelSet.detail.CarModelSetDetailViewModel'
	],

	viewModel: {
		type: 'sdbpCarModelSetDetailViewModel'
	},

	controller: 'sdbpCarModelSetDetailController',

	title: SDBP.i18n.text.view.carModelSet.detail.CarModelSetDetail.TITLE,

	modeHolder: true,
	bind: {
		mode: '{tabMode}',
		title: '{tabTitle}'
	},
	listeners: {
		render: 'onRefresh',
	},

	bbar: [
		'->',
		BC.component.Button.createButtonEdit({
			handler: 'onEdit',
			hidden: true,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
			bind: {
				permissionLevel: '{carModelSetDetail.carModelSetModificationPermissionLevel}'
			}
		}),
		BC.component.Button.createButtonDelete({
			handler: 'onDelete',
			hidden: true,
			bind: {
				permissionLevel: '{carModelSetDetail.carModelSetDeletionPermissionLevel}'
			}
		}),
		BC.component.Button.createButtonSave({
			handler: 'onSave',
			formBind: true,
			hidden: true,
		}),
		BC.component.Button.createButtonCancel({
			handler: 'onEditCancel',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
		})
	],

	items: [
		{
			xtype: 'bcFormPanel',
			bindToRecord: 'carModelSetDetail',
			markEditableFields: true,

			layout: {
				type: 'hbox',
				align: 'stretch'
			},
			flex: 1,
			height: 500,
			items: [
				{
					xtype: 'fieldset',
					layout: {
						type: 'vbox',
						align: 'stretch'
					},
					width: 450,
					defaults: {
						labelWidth: 250,
						margin: '6 0 0 0',
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
					},
					items: [
						{
							xtype: 'bcPrimitiveValueCombobox',
							fieldLabel: SDBP.i18n.text.view.carModelSet.detail.CarModelSetDetail.row.YEAR,
							metadata: SDBP.modelGen.admin.car.CarModelSetDetailOTOModel.metadata.year,
							permissionLevel: SDBP.modelGen.admin.car.CarModelSetDetailOTOModel.metadata.yearFieldPermissionLevel,
							editable: false,
							forceSelection: true,
							queryCaching: false,
							bind: {
								store: '{availableYearStore}'
							}
						},
						{
							xtype: 'bcKeyValueCombo',
							fieldLabel: SDBP.i18n.text.view.carModelSet.detail.CarModelSetDetail.row.PLANNINGINSTRUMENTTYPE,
							editable: false,
							forceSelection: true,
							metadata: SDBP.modelGen.admin.car.CarModelSetDetailOTOModel.metadata.planningInstrumentType,
							permissionLevel: SDBP.modelGen.admin.car.CarModelSetDetailOTOModel.metadata.planningInstrumentTypeFieldPermissionLevel,
							bind: {
								store: '{availablePlanningInstrumentTypeStore}'
							}
						},
						{
							xtype: 'bcCheckBox',
							fieldLabel: SDBP.i18n.text.view.carModel.detail.CarModelSetDetail.row.ACTIVE,
							metadata: SDBP.modelGen.admin.car.CarModelSetDetailOTOModel.metadata.active,
							permissionLevel: SDBP.modelGen.admin.car.CarModelSetDetailOTOModel.metadata.activeFieldPermissionLevel,
						},
						{
							xtype: 'bcDisplayField',
							fieldLabel: SDBP.i18n.text.view.carModel.detail.CarModelSetDetail.row.CREATEDAT,
							metadata: SDBP.modelGen.admin.car.CarModelSetDetailOTOModel.metadata.createdAt,
						},
						{
							xtype: 'bcDisplayField',
							fieldLabel: SDBP.i18n.text.view.carModel.detail.CarModelSetDetail.row.CREATEDBYUSERNAME,
							metadata: SDBP.modelGen.admin.car.CarModelSetDetailOTOModel.metadata.createdByUserName,
						},
						{
							xtype: 'bcDisplayField',
							fieldLabel: SDBP.i18n.text.view.carModel.detail.CarModelSetDetail.row.CHANGEDAT,
							metadata: SDBP.modelGen.admin.car.CarModelSetDetailOTOModel.metadata.changedAt,
						},
						{
							xtype: 'bcDisplayField',
							fieldLabel: SDBP.i18n.text.view.carModel.detail.CarModelSetDetail.row.CHANGEDBYUSERNAME,
							metadata: SDBP.modelGen.admin.car.CarModelSetDetailOTOModel.metadata.changedByUserName,
						},
					]
				},
				{
					xtype: 'fieldset',
					layout: {
						type: 'vbox',
						align: 'stretch'
					},
					defaults: {
						margin: '6 0 0 0',
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
					},
					items: [
						{
							xtype: 'bcMultiSelectorField',
							metadata: SDBP.modelGen.admin.car.CarModelSetDetailOTOModel.metadata.carModelList,
							width: 400,
							scrollable: 'y',
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
							multiSelector: {
								maxHeight: 350,
								reloadSearchStoreOnPopupExpand: true,
								bind: {
									store: '{carModelSetListStore}'
								},
								viewConfig: {
									forceFit: false,
									plugins: [{
										ptype: 'gridviewdragdrop',
										pluginId: 'gridviewdragdrop-car-model-list'
									}],
									copy: false
								},

								columns: {
									items: [
										{
											xtype: 'gridcolumn',
											text: SDBP.i18n.text.view.carModelSet.detail.CarModelSetDetail.column.CARLINECODE,
											dataIndex: SDBP.modelGen.admin.car.CarModelSetMemberItemOTOModel.metadata.carModelCode.name,
											flex: 1,
										},
										{
											xtype: 'gridcolumn',
											text: SDBP.i18n.text.view.carModelSet.detail.CarModelSetDetail.column.BEZEICHNUNG,
											dataIndex: SDBP.modelGen.admin.car.CarModelSetMemberItemOTOModel.metadata.carModelName.name,
											flex: 2,
										},
										{
											xtype: 'gridcolumn',
											text: SDBP.i18n.text.view.carModelSet.detail.CarModelSetDetail.column.MARKE,
											dataIndex: SDBP.modelGen.admin.car.CarModelSetMemberItemOTOModel.metadata.carBrand,
											renderer: function (value, metadata, record) {
												return record.data.carBrand.text;
											},
											flex: 1,
										}
									],
								},
								search: {
									xtype: 'sdbpMultiSelectorTreeSearchCarModelSet',
									field: SDBP.modelGen.admin.car.AvailableCarModelSetMemberItemOTOModel.metadata.itemName.name,
									width: 300,
									minHeight: 400,
									bind: {
										store: '{carModelSetListSearchStore}'
									},
								},
							},
						},
					],
				},
			]
		}
	],
});