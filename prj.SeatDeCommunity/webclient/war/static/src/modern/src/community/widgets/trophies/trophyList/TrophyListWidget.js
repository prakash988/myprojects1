/**
 *
 * @author adam.dressler
 * @since 13.06.2019
 */
Ext.define('SDSC.community.widgets.trophies.trophyList.TrophyListWidget', {
	extend: 'SDSC.component.widget.AbstractWidget',
	alias: 'widget.sdscTrophyListWidget',

	requires: [
		'BC.data.Store',
		'BC.field.DisplayField',
		'BC.i18n',
		'BC.i18n.Localizator',
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'BC.utils.ComponentConstants',
		'BC.utils.LinkUtils',
		'Ext.dataview.Component',
		'Ext.layout.HBox',
		'Ext.layout.VBox',
		'Ext.util.Base64',
		'SDSC.component.trophies.TrophyImageBox',
		'SDSC.i18n'
	],

	required: [
		'BC.utils.LinkUtils',
		'SDSC.i18n'
	],

	controller: 'sdscTrophyListWidgetController',
	viewModel: { type: 'sdscTrophyListWidgetViewModel' },

	listeners: {
		onWidgetInit: 'onWidgetInit',
		refresh: 'onRefresh'
	},

	bind: {
		title: '{widgetTitle}'
	},

	/**
	 *
	 * @param {String} newWidgetType
	 */
	updateWidgetType: function (newWidgetType) {
		this.getViewModel().set('widgetType', newWidgetType);
	},

	updateWidgetContextData: function (widgetContextData) {
		var params = widgetContextData || {};

		this.getViewModel().set('trophyStoreParams', params);
	},

	items: [
		{
			xtype: 'componentdataview',
			reference: 'trophiesList',
			cls: 'trophy-component-dataview',
			margin: '10 0 0 10',
			plugins: {
				sdscListPaging: true
			},
			bind: {
				store: '{trophyStore}'
			},
			itemConfig: {
				border: null,
				cls: 'no-border',
				layout: {
					type: 'vbox',
					align: 'center',
					pack: 'center'
				},
				viewModel: true,
				// margin: '10 200 10 200',
				items: [
					{
						xtype: 'container',
						layout: 'hbox',
						width: 700,
						items: [
							//left
							{
								flex: { grow: 0 },
								xtype: 'container',
								padding: '0 10',
								layout: 'vbox',
								items: [
									{
										xtype: 'container',
										margin: '10px 0',
										padding: '2px 0',
										style: {
											'text-align': 'center',
											'height': '20px',
											'width': '100px',
											'background-color': 'var(--accent-color)',
											'border-radius': '4px',
											'font-size': '1.2em'
										},
										bind: {
											html: '{record.trophyState.text}',
											cls: "{record.trophyState.id === '" + SDSC.EnumMetadata.competition.TrophyState.constants.CLOSED.name + "'? 'STATE-CLOSED' : 'STATE-NOT-CLOSED'}"
										}
									},
									{
										xtype: 'sdscTrophyImageBox',
										margin: '10px 20px',
										width: 90,
										height: 110,
										imageType: SDSC.EnumMetadata.resource.ImageType.constants.SMALL.name,
										imageBackgroundColor: 'white',
										style: {
											'margin': 'auto;'
										},
										bind: {
											imageId: '{record.imageInfo.imageId}',
											isGray: '{!record.won}'
										}
									}
								]
							},
							//middle
							{
								flex: { grow: 1 },
								xtype: 'container',
								layout: 'vbox',
								items: [
									{
										xtype: 'bcDisplayField',
										style: 'font-size:1.2em; margin-bottom: 20px',
										cls: 'trophy-title',
										bind: {
											html: '{record.trophyTitle}'
										}
									},
									{
										xtype: 'componentdataview',
										cls: 'award-field-list',
										style: 'margin-bottom: 15px',
										hidden: true,
										bind: {
											hidden: '{!record.awardFieldList.length}'
										},
										layout: {
											type: 'vbox'
										},
										store: {
											type: 'bcStore'
										},
										listeners: {
											painted: function () {
												var awardFieldList = this.lookupViewModel().getData().record.get('awardFieldList');
												this.getStore().loadRawData(awardFieldList);
											}
										},
										itemConfig: {
											xtype: 'bcDisplayField',
											viewModel: true,
											labelWidth: 150,
											flex: 1,
											bind: {
												label: '{record.label}',
												value: '{record.value}'
											}
										}
									},
									{
										xtype: 'container',
										maxWidth: 500,
										cls: 'award-description',
										hidden: true,
										bind: {
											html: '{record.description}',
											hidden: '{!record.description}',
											cls: 'award-description' + ' ' + "{record.description && record.description !== ' ' ? 'bottom-margin-15' : 'bottom-margin-0' }"
										}
									},
									{
										xtype: 'componentdataview',
										cls: 'award-custom-field-list',
										style: 'margin-bottom: 10px',
										hidden: true,
										bind: {
											hidden: '{!record.fieldList}'
										},
										store: {
											type: 'bcStore'
										},
										listeners: {
											painted: function () {
												var fieldList = this.lookupViewModel().getData().record.get('fieldList');

												this.getStore().loadRawData(fieldList);
											}
										},
										itemConfig: {
											xtype: 'bcDisplayField',
											viewModel: true,
											labelWidth: 150,
											flex: 1,
											bind: {
												label: '{record.label}',
												value: '{record.value}'
											}
										}
									},
									{
										xtype: 'container',
										cls: 'award-competition-link',
										style: 'margin-bottom: 25px',
										encodeHtml: false,
										listeners: {
											painted: function () {
												var me = this,
													competitionInformationViewingPermissionLevel = this.lookupViewModel().getData().record.get('competitionInformationViewingPermissionLevel'),
													competitionName = this.lookupViewModel().get('record.competitionName'),
													competitionId = this.lookupViewModel().get('record.competitionId');

												competitionName = ' &bdquo;' + competitionName + '&rdquo;';

												if (BC.utils.BehaviorUtils.isEnabled(competitionInformationViewingPermissionLevel)) {
													var linkText = SDSC.i18n.text.HIER_FINDEST_DU_ALLE_DETAILS_ZUM_WETTBEWERB + competitionName;

													var link = BC.utils.LinkUtils.generateLink(linkText, function () {
														me.lookupController().redirectTo(SDSC.EnumMetadata.view.ViewType.constants.COMPETITION_INFORMATION.routeName + '/' +
															Ext.util.Base64.encode(Ext.JSON.encode({ competitionId: competitionId })),
															true);
													}, false, true);

													this.setHtml(link);
												}
											}
										}
									}
								]
							},
							//right
							{
								flex: { grow: 0 },
								xtype: 'container',
								layout: 'vbox',
								style: {
									'text-align': 'right',
									'margin-top': '9px',
									'font-size': '1.2em'
								},
								listeners: {
									painted: function () {
										var result = '';
										var me = this;
										var record = me.lookupViewModel().get('record');
										var won = record.get('won');
										var trophyAwardTypeList = record.get('trophyAwardTypeList');

										if (won) {
											this.addCls('green-text')
										} else {
											this.removeCls('green-text')
										}

										if (record) {
											var coins = record.get('coins');
											var points = record.get('points');
											var bonus = record.get('bonus');

											coins = coins || 0;
											points = points || 0;
											bonus = bonus || 0;

											bonus = BC.utils.CommonUtils.numberFormat(bonus, BC.utils.ComponentConstants.numberFormat.decimal);

											if (trophyAwardTypeList.indexOf(SDSC.EnumMetadata.competition.TrophyAwardType.constants.BONUS.name) !== -1) {
												result = bonus.toString() + ' ' + SDSC.i18n.text.EUR + '<br>'
											}

											if (trophyAwardTypeList.indexOf(SDSC.EnumMetadata.competition.TrophyAwardType.constants.POINTS.name) !== -1) {
												result = result + points.toString() + ' ' + SDSC.i18n.text.PUNKTE + '<br>';
											}

											if (trophyAwardTypeList.indexOf(SDSC.EnumMetadata.competition.TrophyAwardType.constants.COINS.name) !== -1) {
												result = result + coins.toString() + ' ' + SDSC.i18n.text.COINS;
											}

											me.setHtml(result);
										}
									}
								}
							}
						]
					},
					{
						xtype: 'component',
						width: 700,
						cls: 'trophy-separator'
					}
				]
			}
		}
	]
});
