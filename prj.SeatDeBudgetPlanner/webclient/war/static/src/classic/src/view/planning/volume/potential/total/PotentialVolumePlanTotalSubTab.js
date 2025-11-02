/**
 * Potential Volume Plan Total Sub Tab
 *
 * @author solana
 * @since 12-Oct-21
 */
Ext.define('SDBP.view.planning.volume.potential.total.PotentialVolumePlanTotalSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.sdbpPotentialVolumePlanTotalSubTab',

	requires: [
		'BC.component.Button',
		'BC.component.form.FormPanel',
		'BC.utils.BehaviorUtils',
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.form.CheckboxGroup',
		'Ext.form.FieldSet',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'SDBP.i18n',
		'SDBP.view.planning.volume.potential.PotentialVolumePlanGridPanel',
		'SDBP.view.planning.volume.potential.total.PotentialVolumePlanTotalSubTabController',
		'SDBP.view.planning.volume.potential.total.PotentialVolumePlanTotalSubTabViewModel'
	],


	viewModel: {
		type: 'sdbpPotentialVolumePlanTotalSubTabViewModel'
	},
	controller: 'sdbpPotentialVolumePlanTotalSubTabController',

	modeHolder: true,
	mode: 'view',

	title: SDBP.i18n.text.view.planning.volume.potential.total.PotentialVolumePlanTotal.TITLE,

	listeners: {
		render: 'onRefresh'
	},
	dockedItems: [{
		xtype: 'toolbar',
		dock: 'top',
		items: [
			BC.component.Button.createButtonNew({
				text: SDBP.i18n.text.view.planning.volume.potential.total.button.CREATESECTION,
				handler: 'onCreateSection',
				bind: {
					modeBehavior: '{sectionCreatingModeBehavior}',
				}

			}),
			{
				xtype: 'button',
				iconCls: 'btn-icon-sync',
				text: SDBP.i18n.text.NEU_BERECHNEN,
				handler: 'onCalculate',
				bind: {
					modeBehavior: '{calculationModeBehavior}',
				}
			}
		],
	}],

	layout: {
		type: 'vbox',
		align: 'stretch'
	},
	margin: 0,
	padding: 0,
	items: [
		{
			xtype: 'container',
			autoScroll: true,
			padding: 0,
			margin: '5 10 0 10',
			height: '100%',
			layout: {
				type: 'hbox'
			},
			items: [
				{
					xtype: 'container',
					width: 900,
					margin: '0 20 0 0',
					items: [
						{
							xtype: 'sdbpPotentialVolumePlanGridPanel',
							autoScroll: true,
							bind: {
								store: '{carModelListStore}',
								hidden: '{carModelListHidden}',
							},
						},

					]
				},
				{
					xtype: 'bcFormPanel',
					markEditableFields: false,
					bindToRecord: 'sectionData',
					reference: 'sectionDataFormPanel',
					bodyStyle: { "background-color": "white" },
					fieldDefaults: {
						labelWidth: 150,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
					},
					layout: {
						type: 'vbox',
					},
					items: [
						{
							//xtype: 'fieldset',
							xtype: 'container',
							layout: {
								type: 'vbox',
								align: 'stretch'
							},
							minWidth: 200,
							items: [{
								xtype: 'checkboxgroup',
								layout: {
									type: 'vbox',
									align: 'stretch'
								},
								listeners: {
									change: 'onCheckboxGroupChange'
								},
								reference: 'planningSectionListCheckBoxGroup',
							},
								{
									xtype: 'container',
									items: [
										{
											xtype: 'button',
											width: 150,
											text: SDBP.i18n.text.FILTER_ANWENDEN,
											handler: 'filterData',
											formBind: true,
											iconCls: 'icon-filter',
											bind: {
												hidden: '{!carModelListHidden}',
											},
											hidden: true,
										},
									]
								}]
						}
					]
				}
			]
		}
	],
});
