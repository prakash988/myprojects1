/**
 * Volume plan detail view
 *
 * @author marek.svoboda
 * @since 04.10.2021
 */
Ext.define('SDBP.view.planning.volume.potential.PotentialVolumePlanDetailTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.sdbpPotentialVolumePlanDetailTab',

	requires: [
		'BC.component.form.DisplayField',
		'BC.plugin.RefreshManagerPlugin',
		'BC.view.tab.SlaveTabPanel',
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'SDBP.i18n',
		'SDBP.modelGen.planning.volume.potential.PotentialVolumePlanDetailOTOModel',
		'SDBP.view.planning.volume.potential.PotentialVolumePlanDetailTabController',
		'SDBP.view.planning.volume.potential.PotentialVolumePlanDetailTabViewModel',
		'SDBP.view.planning.volume.potential.PotentialVolumePlanValidationResultDialog',
		'SDBP.view.planning.volume.potential.total.PotentialVolumePlanTotalSubTab'
	],

	lazyItems: [
		{
			xtype: 'sdbpPotentialVolumePlanValidationResultDialog',
			lazyConfigName: 'potentialVolumePlanValidationResultDialog',
		},
	],

	viewModel: { type: 'sdbpPotentialVolumeDetailTabViewModel' },
	controller: 'sdbpPotentialVolumeDetailTabController',


	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	modeHolder: true,
	mode: 'view',

	listeners: {
		render: 'onRender'
	},

	bind: {
		title: '{title}'
	},

	bbar: [
		'->',
		{
			xtype: 'button',
			text: SDBP.i18n.text.view.planning.volume.potential.detail.button.CHECK,
			iconCls: 'btn-icon-check-circle',
			handler: 'onValidate',
			bind: {
				modeBehavior: '{validateModeBehavior}',
			}
		},
		{
			xtype: 'button',
			text: SDBP.i18n.text.view.planning.volume.potential.detail.button.EINFRIEREN,
			iconCls: 'btn-icon-freeze',
			handler: 'onFreezeHandler',
			bind: {
				modeBehavior: '{freezeModeBehavior}',
			}
		},
		BC.component.Button.createButtonExport({
			handler: 'onExport',
			bind: {
				modeBehavior: '{exportModeBehavior}',
			}
		}),
		{
			xtype: 'button',
			text: SDBP.i18n.text.view.planning.volume.potential.detail.button.PUBLIZIEREN,
			iconCls: 'btn-icon-publish',
			handler: 'onPublishHandler',
			bind: {
				modeBehavior: '{publishModeBehavior}',
			}
		},
	],

	items: [
		{
			xtype: 'container',
			padding: 10,
			margin: '5 0 0 5',
			layout: {
				type: 'hbox'
			},
			items: [
				{
					xtype: 'container',
					layout: {
						type: 'vbox',
						align: 'stretch'
					},
					width: 440,
					defaults: {
						xtype: 'bcDisplayField',
						labelWidth: 120
					},
					items: [
						{
							fieldLabel: SDBP.i18n.text.NAME,
							bind: '{potentialVolumePlanRecord.' + SDBP.modelGen.planning.volume.potential.PotentialVolumePlanDetailOTOModel.metadata.planName.name + '}'
						},
						{
							fieldLabel: SDBP.i18n.text.ERSTELLT_AM,
							bind: '{potentialVolumePlanRecord.' + SDBP.modelGen.planning.volume.potential.PotentialVolumePlanDetailOTOModel.metadata.createdAt.name + '}'
						},
						{
							fieldLabel: SDBP.i18n.text.ERSTELLT_DURCH,
							bind: '{potentialVolumePlanRecord.' + SDBP.modelGen.planning.volume.potential.PotentialVolumePlanDetailOTOModel.metadata.createdByUserName.name + '}'
						}
					]
				}, {
					xtype: 'container',
					layout: {
						type: 'vbox',
						align: 'stretch'
					},
					width: 400,
					margin: '0 0 0 10',
					defaults: {
						xtype: 'bcDisplayField',
						labelWidth: 140
					},
					items: [
						{
							fieldLabel: SDBP.i18n.text.view.planning.volume.potential.LETZTE_ANDERUNG_AM,
							bind: '{potentialVolumePlanRecord.' + SDBP.modelGen.planning.volume.potential.PotentialVolumePlanDetailOTOModel.metadata.changedAt.name + '}',
						},
						{
							fieldLabel: SDBP.i18n.text.view.planning.volume.potential.PotentialVolumePlanDetailTab.CHANGEDBYUSERNAME,
							bind: '{potentialVolumePlanRecord.' + SDBP.modelGen.planning.volume.potential.PotentialVolumePlanDetailOTOModel.metadata.changedByUserName.name + '}'
						}
					]
				}, {
					xtype: 'container',
					layout: {
						type: 'vbox',
						align: 'stretch'
					},
					width: 400,
					margin: '0 0 0 10',
					defaults: {
						xtype: 'bcDisplayField',
						labelWidth: 100
					},
					items: [
						{
							fieldLabel: SDBP.i18n.text.STATUS,
							bind: '{potentialVolumePlanRecord.' + SDBP.modelGen.planning.volume.potential.PotentialVolumePlanDetailOTOModel.metadata.state.name + '.text}',
						},
						{
							fieldLabel: SDBP.i18n.text.view.planning.volume.potential.STATUS_VOM,
							bind: '{potentialVolumePlanRecord.' + SDBP.modelGen.planning.volume.potential.PotentialVolumePlanDetailOTOModel.metadata.stateChangedAt.name + '}'
						}, {
							fieldLabel: SDBP.i18n.text.view.planning.volume.potential.STATUS_DURCH,
							bind: '{potentialVolumePlanRecord.' + SDBP.modelGen.planning.volume.potential.PotentialVolumePlanDetailOTOModel.metadata.stateChangedByUserName.name + '}'
						}
					]
				},

			]
		}
		, {
			xtype: 'bcSlaveTabPanel',
			reference: 'potentialVolumePlanDetailSubTabPanel',
			flex: 1,
			plugins: [{
				ptype: 'bcRefreshManagerPlugin',
				xtypeDependencyMap: true,
				eventDependencyMap: {
					refresh: 'refresh',
					datachanged: 'refresh'
				}
			}],
			bind: {
				tabPermissions: '{potentialVolumePlanRecord}',
				defaultActiveTab: '{defaultActiveTab}',
			},
			listeners: {
				reconfigure: 'onSubTabReconfigure'
			},
			tabItems: [
				{
					xtype: 'sdbpPotentialVolumePlanTotalSubTab',
					reference: 'potentialVolumePlanTotalSubTab',
					tabPermissionName: SDBP.modelGen.planning.volume.potential.PotentialVolumePlanDetailOTOModel.metadata.viewPotentialBasedVolumePlanTotalDataPermissionLevel.name,
					listeners: {
						createSectionTab: 'onCreateSectionTab',
						calculateSubTab: 'onCalculateSubTab'
					}
				}
			]

		}
	]
});
