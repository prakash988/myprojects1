/**
 * Car Model detail
 *
 * @author ilja.meleskevic
 * @since 17/07/2023
 */
Ext.define('SDBP.view.carModel.detail.CarModelDetail', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.sdbpCarModelDetail',

	requires: [
		'BC.component.form.CheckBox',
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.TextArea',
		'BC.component.form.TextField',
		'BC.utils.BehaviorUtils',
		'Ext.container.Container',
		'Ext.form.FieldSet',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'SDBP.i18n',
		'SDBP.modelGen.admin.car.CarModelDetailOTOModel',
		'SDBP.view.carModel.detail.CarModelDetailController',
		'SDBP.view.carModel.detail.CarModelDetailViewModel'
	],

	viewModel: {
		type: 'sdbpCarModelDetailViewModel'
	},

	controller: 'sdbpCarModelDetailController',

	title: SDBP.i18n.text.view.carModel.detail.CarModelDetail.TITLE,

	modeHolder: true,
	bind: {
		mode: '{tabMode}',
		title: '{tabTitle}'
	},
	listeners: {
		render: 'onRefresh',
	},
	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	bbar: [
		'->',
		BC.component.Button.createButtonNew({
			handler: 'onBtnCreateNew',
			hidden: true,
			bind: {
				permissionLevel: '{carModelDetail.carBrandFieldPermissionLevel}'
			}
		}),

		BC.component.Button.createButtonEdit({
			handler: 'onEdit',
			hidden: true,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
			bind: {
				permissionLevel: '{carModelDetail.carModelModificationPermissionLevel}'
			}
		}),
		BC.component.Button.createButtonDelete({
			handler: 'onDelete',
			hidden: true,
			bind: {
				permissionLevel: '{carModelDetail.carModelDeletionPermissionLevel}'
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
			bindToRecord: 'carModelDetail',
			markEditableFields: true,

			layout: {
				type: 'vbox',
				align: 'stretch'
			},

			items: [
				{
					xtype: 'container',
					layout: {
						type: 'hbox',
						align: 'stretch'
					},
					autoScroll: true,
					items: [
						{
							xtype: 'fieldset',
							layout: {
								type: 'vbox',
							},
							width: '50%',
							defaults: {
								labelWidth: 250,
								margin: '6 0 0 0',
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
							},
							items: [
								{
									xtype: 'bcKeyValueCombo',
									fieldLabel: SDBP.i18n.text.view.carModel.detail.CarModelDetail.row.CARBRAND,
									editable: false,
									forceSelection: true,
									metadata: SDBP.modelGen.admin.car.CarModelDetailOTOModel.metadata.carBrand,
									bind: {
										store: '{availableCarBrands}'
									},
									permissionLevel: SDBP.modelGen.admin.car.CarModelDetailOTOModel.metadata.carBrandFieldPermissionLevel,

								},
								{
									xtype: 'bcTextField',
									fieldLabel: SDBP.i18n.text.view.carModel.detail.CarModelDetail.row.CARMODELCODE,
									metadata: SDBP.modelGen.admin.car.CarModelDetailOTOModel.metadata.carModelCode,
									permissionLevel: SDBP.modelGen.admin.car.CarModelDetailOTOModel.metadata.carModelCodeFieldPermissionLevel,
								},
								{
									xtype: 'bcCheckBox',
									fieldLabel: SDBP.i18n.text.view.carModel.detail.CarModelDetail.row.ACTIVE,
									metadata: SDBP.modelGen.admin.car.CarModelDetailOTOModel.metadata.active,
									permissionLevel: SDBP.modelGen.admin.car.CarModelDetailOTOModel.metadata.activeFieldPermissionLevel,
								},
								{
									xtype: 'bcTextArea',
									fieldLabel: SDBP.i18n.text.view.carModel.detail.CarModelDetail.row.CARMODELNAME,
									metadata: SDBP.modelGen.admin.car.CarModelDetailOTOModel.metadata.carModelName,
									grow: true,
									growMax: 60,
									width: '50%',
								},
								{
									xtype: 'bcDisplayField',
									fieldLabel: SDBP.i18n.text.view.carModel.detail.CarModelDetail.row.CREATEDAT,
									metadata: SDBP.modelGen.admin.car.CarModelDetailOTOModel.metadata.createdAt,
								},
								{
									xtype: 'bcDisplayField',
									fieldLabel: SDBP.i18n.text.view.carModel.detail.CarModelDetail.row.CREATEDBYUSERNAME,
									metadata: SDBP.modelGen.admin.car.CarModelDetailOTOModel.metadata.createdByUserName,
								},
								{
									xtype: 'bcDisplayField',
									fieldLabel: SDBP.i18n.text.view.carModel.detail.CarModelDetail.row.CHANGEDAT,
									metadata: SDBP.modelGen.admin.car.CarModelDetailOTOModel.metadata.changedAt,
								},
								{
									xtype: 'bcDisplayField',
									fieldLabel: SDBP.i18n.text.view.carModel.detail.CarModelDetail.row.CHANGEDBYUSERNAME,
									metadata: SDBP.modelGen.admin.car.CarModelDetailOTOModel.metadata.changedByUserName,
								},
							]
						},
					]
				},
			]
		}
	],
});