/**
 *
 * @author adam.dressler
 * @since 15.02.2019
 */
Ext.define('SDSC.community.widgets.competition.overview.CompetitionOverviewWidget', {
	extend: 'SDSC.component.widget.AbstractWidget',
	alias: 'widget.sdscCompetitionOverviewWidget',

	requires: [
		'BC.EnumMetadata',
		'BC.field.DisplayField',
		'BC.utils.BehaviorUtils',
		'BC.utils.LinkUtils',
		'BC.utils.RequestUtils',
		'Ext.layout.HBox',
		'Ext.layout.VBox',
		'Ext.util.Base64',
		'SDSC.i18n'
	],

	controller: 'sdscCompetitionOverviewWidgetController',
	viewModel: { type: 'sdscCompetitionOverviewWidgetViewModel' },

	widgetType: SDSC.EnumMetadata.view.WidgetType.constants.COMPETITION_OVERVIEW.name,

	listeners: {
		refresh: 'onRefresh'
	},

	bind: {
		title: '{competitionOverview.competitionOverviewName}'
	},

	padding: 0,

	cls: 'widget-panel no-top-border',

	layout: 'vbox',
	flex: 0,

	showLinkButton: true,
	linkButtonCallback: function () {
		var me = this,
			vm = me.lookupViewModel(),
			competitionViewingPermissionLevel = vm.get('competitionOverview.competitionViewingPermissionLevel'),
			overviewType = vm.get('competitionOverview.overviewType'),
			competitionId = vm.get('competitionId'),
			ViewTypes = SDSC.EnumMetadata.view.ViewType.constants,
			viewType = SDSC.EnumMetadata.competition.CompetitionOverviewType.constants[overviewType].viewType,
			routeName = ViewTypes[viewType].routeName;

		if (overviewType === SDSC.EnumMetadata.admin.CustomWidgetLinkType.constants.SLOT_MACHINE.name) {
			BC.utils.RequestUtils
				.ajax({
					url: 'slotMachine/readSlotMachineUrl.json',
					params: {
						competitionId: competitionId
					}
				})
				.then(function (result) {
					if (result.success && result.data) {
						window.location.href = result.data.url
					}
				})
				.done();

		} else if (competitionId && routeName && competitionViewingPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			me.lookupController().redirectTo(routeName + '/' + Ext.util.Base64.encode(Ext.JSON.encode({ competitionId: competitionId })), true)
		}
	},

	items: [
		{
			xtype: 'container',
			reference: 'headerCnt',
			bind: {
				cls: '{headerCls}'
			},
			listeners: {
				changeHeaderCls: function (cls) {
					this.setCls(cls.cls);
				},
				painted: function () {
					var me = this;
					this.el.dom.addEventListener('click', function () {
						var vm = me.lookupViewModel(),
							competitionViewingPermissionLevel = vm.get('competitionOverview.competitionViewingPermissionLevel'),
							overviewType = vm.get('competitionOverview.overviewType'),
							competitionId = vm.get('competitionId'),
							ViewTypes = SDSC.EnumMetadata.view.ViewType.constants,
							viewType = SDSC.EnumMetadata.competition.CompetitionOverviewType.constants[overviewType].viewType,
							routeName = ViewTypes[viewType].routeName;

						if (overviewType === SDSC.EnumMetadata.admin.CustomWidgetLinkType.constants.SLOT_MACHINE.name) {
							BC.utils.RequestUtils
								.ajax({
									url: 'slotMachine/readSlotMachineUrl.json',
									params: {
										competitionId: competitionId
									}
								})
								.then(function (result) {
									if (result.success && result.data) {
										window.location.href = result.data.url
									}
								})
								.done();

						} else if (competitionId && routeName && competitionViewingPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
							me.lookupController().redirectTo(routeName + '/' + Ext.util.Base64.encode(Ext.JSON.encode({ competitionId: competitionId })), true)
						}
					})
				}
			}
		},
		{
			xtype: 'container',
			cls: 'default-margin',
			hidden: true,
			bind: {
				hidden: '{hideSalesmanStatus}'
			},
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			items: [
				{
					xtype: 'container',
					layout: 'hbox',
					items: [
						{
							xtype: 'bcDisplayField',
							cls: 'competition-overview-position no-padding-margin',
							label: SDSC.i18n.text.MEINE_PLATZIERUNG,
							labelWidth: 160,
							hidden: true,
							encodeHtml: false,
							bind: {
								value: '{competitionOverview.position}',
								hidden: '{!competitionOverview.position}'
							},
							renderer: function (value) {
								var vm = this.lookupViewModel();

								if (value && BC.utils.BehaviorUtils.isEnabled(vm.get('competitionOverview.competitionViewingPermissionLevel'))) {
									var controller = this.lookupController(),
										competitionId = vm.get('competitionId');

									return '<b>' + BC.utils.LinkUtils.generateLink(value, function () {
										controller.redirectTo('competition-rankings/' + Ext.util.Base64.encode(Ext.JSON.encode({ competitionId: competitionId })), true);
									}) + '</b>'
								}

								return value
							}
						},
						{
							xtype: 'container',
							margin: '7 0 0 12',
							hidden: true,
							bind: {
								hidden: '{!competitionOverview.winner}',
								cls: '{competitionOverview.competitionCode}' + '-winner-icon'
							}
						}
					]
				},
				{
					xtype: 'bcDisplayField',
					cls: 'no-padding-margin',
					label: SDSC.i18n.text.MEINE_VERKAUFE,
					bodyAlign: 'end',
					labelWidth: 200,
					bind: {
						value: '{competitionOverview.salesCount}'
					}
				},
				{
					xtype: 'bcDisplayField',
					cls: 'no-padding-margin',
					label: SDSC.i18n.text.MEINE_PUNKTE,
					bodyAlign: 'end',
					labelWidth: 200,
					bind: {
						value: '{competitionOverview.points}'
					}
				},
				{
					xtype: 'bcDisplayField',
					cls: 'no-padding-margin',
					label: SDSC.i18n.text.PUNKTE_BIS_ZUM_GEWINN,
					bodyAlign: 'end',
					labelWidth: 200,
					bind: {
						label: '{competitionOverview.remainingPointsToWinLabel}',
						value: '{competitionOverview.remainingPointsToWin}'
					}
				},
				{
					xtype: 'bcDisplayField',
					cls: 'no-padding-margin',
					label: SDSC.i18n.text.MEINE_COINS_AKTUELL,
					bodyAlign: 'end',
					labelWidth: 200,
					bind: {
						value: '{competitionOverview.remainingCoins}'
					}
				}
			]
		}
	]
});
