/**
 * This class is the main view for the modern application. It is specified in app.js as the "mainView"
 * property. That setting automatically applies the "viewport" plugin causing this view to become
 * the body element (i.e., the viewport).
 *
 * @author petr.darbujan
 * @since 12.11.2018
 * @modern
 */
Ext.define('SDSC.view.main.Main', {
	extend: 'Ext.Container',
	alias: 'widget.sdscMain',

	requires: [
		'BC.utils.LinkUtils',
		'Ext.layout.Fit',
		'Ext.layout.HBox',
		'Ext.layout.VBox',
		'SDSC.community.view.*', //This is the root of all view-classes
		'SDSC.community.view.*', //This is the root of all view-classes
		'SDSC.community.widgets.*', //This is the root of all widget-classes
		'SDSC.component.CircleIconButton',
		'SDSC.component.ResponsiveContainer',
		'SDSC.component.view.main.MainAssistBar',
		'SDSC.component.view.main.MainBodyBar',
		'SDSC.component.view.main.MainFooterBar',
		'SDSC.component.view.main.MainHeaderBar',
		'SDSC.component.view.main.MainNavigationBar',
		'SDSC.view.admin.AdministrationConsoleDialog',
		'SDSC.view.main.MainController',
		'SDSC.view.main.MainViewModel'
	],

	viewModel: { type: 'sdscMainViewModel' },
	controller: 'sdscMainController',

	layout: {
		type: 'fit'
	},

	cls: 'sdsc-main',
	/**
	 * @private
	 */
	administrationConsoleDialog: null,
	getAdministrationConsoleDialog: function () {
		if (this.administartionConsoleDialog == null || this.administartionConsoleDialog.destroyed) {

			this.administartionConsoleDialog = this.add({
				xtype: 'sdscAdministrationConsoleDialog'
			})
		}
		return this.administartionConsoleDialog;

	},
	bind: {
		keyMap: '{keyMap}'
	},
	focusable: true,
	tabIndex: 1,
	flex: 1,
	listeners: {
		added: 'onAdded',
		painted: function () {
			var me = this,
				vm = this.lookupViewModel(),
				onResize = function () {
					var carouselWidth = 1145,
						carouselMargin;

					if (window.innerWidth > carouselWidth) {
						carouselMargin = window.innerWidth - carouselWidth;
						carouselMargin = carouselMargin / 2;

						if (Ext.isIE || Ext.browser.is('IE')) {
							me.bodyElement.setWidth(window.innerWidth - 20);
							me.bodyElement.setMinWidth(window.innerWidth - 20);
						}
					} else {
						carouselMargin = 0;

						if (Ext.isIE || Ext.browser.is('IE')) {
							var newWidth = me.down('[cls=sdsc-main-responsive-container]').el.dom.getBoundingClientRect().width + 20;

							me.bodyElement.setWidth(newWidth);
							me.bodyElement.setMinWidth(newWidth);
						}
					}

					if (carouselMargin <= 0) {
						vm.set('carouselMargin', 10);
					} else {
						vm.set('carouselMargin', carouselMargin - 10);
					}
				};
			window.addEventListener('resize', onResize);
			onResize();

			if (Ext.browser.is('IE')) {
				//this.setCls('sdsc-main-ie');
				this.setCls('sdsc-main sdsc-main-ie');
			} else {
				this.setCls('sdsc-main');
			}
		}
	},
	items: [
		{
			xtype: 'sdscResponsiveContainer',
			layout: {
				type: 'hbox',
				align: 'stretch'
			},
			style: 'margin: 0 auto;',
			//to keep gutter width 15px on each side (to use constant margin 15px for all widgets)

			// SEASC-1328 disable all responsive resizing below 1140px container width
			// responsiveConfig: {
			// 	extra_small: {
			// 		width: '100%'
			// 	},
			// 	small: {
			// 		minWidth: 570,
			// 		maxWidth: 570
			// 	},
			// 	medium: {
			// 		minWidth: 750,
			// 		maxWidth: 750
			// 	},
			// 	large: {
			// 		minWidth: 990,
			// 		maxWidth: 990
			// 	},
			// 	extra_large: {
			//
			// 		minWidth: 1170,
			// 		maxWidth: 1170
			// 	}
			// },
			items: [
				{
					bind: {
						width: '{carouselMargin}'
					}
				},
				{
					xtype: 'sdscResponsiveContainer',
					cls: 'sdsc-main-responsive-container',

					layout: {
						type: 'vbox',
						align: 'stretch'
					},
					width: 1140,
					style: 'margin: 0 auto;',

					// SEASC-1328 disable all responsive resizing below 1140px container width
					responsiveConfig: {
						extra_small: {
							width: '100%'
						},
						small: {
							width: 540
						},
						medium: {
							width: 720
						},
						large: {
							width: 960
						},
						extra_large: {
							width: 1140
						}
					},
					items: [
						{
							xtype: 'sdscMainAssistBar'
						},
						{
							xtype: 'sdscMainHeaderBar'
						},
						{
							xtype: 'sdscMainNavigationBar',
							bind: {
								userSessionInfo: '{userSessionInfo}'
							}
						},
						SDSC.component.view.main.MainBodyBar,
						{
							xtype: 'sdscMainFooterBar'
						},
						{
							style: 'position: absolute; top: 60px; width: 100%',
							cls: 'notification-container',
							listeners: {
								painted: function () {
									var me = this,
										notifications = this.lookupViewModel().get('userSessionInfo.systemNotificationList'),
										cSystemNotificationType = SDSC.EnumMetadata.system.SystemNotificationType.constants,
										resolveNotificationUI = function (notification) {
											if (notification === cSystemNotificationType.INFO.name) {
												return 'system-notification-info'
											}
											if (notification === cSystemNotificationType.WARNING.name) {
												return 'system-notification-warning'
											}
											if (notification === cSystemNotificationType.ACTIVITY.name) {
												return 'system-notification-activity'
											}
											if (notification === cSystemNotificationType.SUCCESS.name) {
												return 'system-notification-success'
											}
											throw 'Unsupported notification type' + notification
										};

									notifications.forEach(function (notification) {

										var fixHeight = function () {
											var notifications = me.items && me.items.items,
												lastNotification = notifications && notifications[notifications.length - 1];

											if (lastNotification) {
												me.setHeight(lastNotification.el.dom.getBoundingClientRect().bottom);
												SDSC.component.view.main.MainBodyBar.setMinHeight(me.el.dom.getBoundingClientRect().height);
											}
										};


										var notificationItem = me.add({
												xtype: 'container',
												//cls: 'notification-item',
												ui: resolveNotificationUI(notification.notificationType),
												layout: {
													type: 'hbox'
												},
												items: [
													{
														cls: 'notification-text',
														encodeHtml: false,
														flex: 1
													},
													{
														xtype: 'sdscCircleIconButton',
														ui: 'white',
														iconCls: 'base-font-size x-far fa-times',
														handler: function () {
															this.up('container').destroy();
															if (!me.items.items.length) {
																me.destroy();
																fixHeight();
															}
														},
														cls: 'notification-button-close'
													}
												]
											}),
											link = BC.utils.LinkUtils.generateLink(notification.linkText, function () {
												notificationItem.destroy();
												fixHeight();
												if (!me.items.items.length) {
													me.destroy();
												}

												var params = '';

												if (notification.urlParams) {
													params = '/' + Ext.util.Base64.encode(Ext.JSON.encode(notification.urlParams));
												}

												me.lookupController().redirectTo(SDSC.EnumMetadata.view.ViewType.constants[notification.viewType].routeName + params, true);
											}),
											html = Ext.String.format(notification.message, link);

										if (html) {
											html = html.replace(/(?:\r\n|\r|\n)/g, '<br>');
										}

										notificationItem.items.items[0].setHtml(html);
									});

									me.setHeight(me.el.dom.getBoundingClientRect().height);
									SDSC.component.view.main.MainBodyBar.setMinHeight(me.el.dom.getBoundingClientRect().height);
								}
							}
						}
					]
				},
				{
					bind: {
						width: '{carouselMargin}'
					}
				}
			]
		}
	]
})
;
