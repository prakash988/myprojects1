/**
 * MainLayoutView
 *
 * @author Sreeraj Rajappan
 * @since 16-11-2018
 */
Ext.define('SDSC.component.view.AbstractView', {
	extend: 'SDSC.component.ResponsiveContainer',
	alias: 'widget.sdscAbstractView',

	requires: [
		'BC.utils.RequestUtils',
		'Ext.layout.HBox',
		'Ext.layout.VBox'
	],

	/**
	 * @typedef {Object} SDSC.EnumMetadata.view.ViewTypeItem
	 * @property {string} name
	 * @property {string} mainMenuType
	 * @property {string} viewName
	 * @property {string} routeName
	 */

	cls: 'sdsc-view',

	header: false,

	layout: {
		type: 'hbox',
		align: 'stretch'
	},

	config: {

		/**
		 * @cfg {SDSC.EnumMetadata.view.ViewTypeItem} viewType
		 */
		viewType: null,

		/**
		 * @cfg {Object|null} viewParams
		 */
		viewParams: null,

		/**
		 *  @cfg {Date} lastActivation timestamp
		 */
		lastActivation: null,

		/**
		 * @cfg {String} url reading the view configuration
		 */
		viewConfigurationUrl: null,

		/**
		 * @cfg {SDSC.common.view.ViewConfigurationOTO} viewConfiguration => holds view definitions
		 */
		viewConfiguration: null,

		/**
		 * @cfg {Boolean} refreshConfigurationOnShow => if true viewConfiguration will be always loaded before view is rendered
		 */
		refreshConfigurationOnShow: null,

		/**
		 * @cfg {Boolean} isActivated => restrict reconfigure call to only once per view
		 */
		isActivated: null,

		/**
		 * @cfg {Boolean} layoutReconfigureOnActivation
		 */
		layoutReconfigureOnActivation: true,

		layoutType: null,
	},

	responsiveConfig: {
		extra_small: {
			layoutType: SDSC.EnumMetadata.view.LayoutType.constants.SMALL
		},
		small: {
			layoutType: SDSC.EnumMetadata.view.LayoutType.constants.SMALL
		},
		medium: {
			layoutType: SDSC.EnumMetadata.view.LayoutType.constants.MEDIUM
		},
		large: {
			layoutType: SDSC.EnumMetadata.view.LayoutType.constants.LARGE
		},
		extra_large: {
			layoutType: SDSC.EnumMetadata.view.LayoutType.constants.EXTRA_LARGE
		}
	},

	updateLayoutType: function (oldLayoutType, newLayoutType) {
		if (!newLayoutType || oldLayoutType.name !== newLayoutType.name) {
			this.setLayoutReconfigureOnActivation(true);
		}
	},

	listeners: {
		activate: function () {
			if (this.getLayoutReconfigureOnActivation()) {
				this.setLayoutReconfigureOnActivation(false);
				this.layoutReconfigure();
			}
		}
	},

	layoutReconfigure: function () {
		var me = this;
		if (this.getViewType()) {
			if (!this.layoutConfiguration || me.getRefreshConfigurationOnShow()) {
				me.readViewConfiguration();
			} else {
				me.doReconfigureColumns();
			}
		}
	},

	readViewConfiguration: function (callback) {
		var me = this,
			params = { viewType: me.getViewType().name };

		if (this.getViewParams()) {
			Ext.apply(params, this.getViewParams());
		}

		BC.utils.RequestUtils
			.ajax({
				url: me.getViewConfigurationUrl(),
				params: params
			})
			.then(function (result) {
				if (result.success && result.data) {
					me.layoutConfiguration = result.data;
					(callback)
						? callback()
						: me.doReconfigureColumns();
				}
			})
			.done();
	},

	doReconfigureColumns: function () {
		var me = this;

		this.moveWidgetsToBacklog();
		this.clearColumns();

		if (this.getLayoutType().layoutType && this.layoutConfiguration) {
			var backlog = me.getBacklog(),
				columnConfigurationList = me.layoutConfiguration.layoutConfigurationList,
				newLayoutConfing = columnConfigurationList[this.getLayoutType().layoutType - 1];

			var getColCls = function (index, length) {
				if (index === 0 && length === 1) {
					return 'sdsc-single-layout-column'
				}

				if (index === 0) {
					return 'sdsc-first-layout-column'
				}

				if (index === length - 1) {
					return 'sdsc-last-layout-column'
				}

				return 'sdsc-middle-layout-column'
			};

			// loop through columns from BL
			newLayoutConfing.columnConfigurationList.forEach(function (column, index, columns) {
				column.widgetConfigurationList.forEach(function (widgetConfig) {

					var col = me.getAt(index);

					if (!col || col.isBacklog) {
						col = me.insert(index, {
							xtype: 'container',
							layout: 'vbox',
							cls: 'sdsc-layout-col',
							flex: column.colSpan
						})
					}

					var widgetXtype = 'sdsc' + SDSC.EnumMetadata.view.WidgetType.constants[widgetConfig.widgetType].widgetName, widgetClass;
					/**
					 * {@type SDSC.component.widget.AbstractWidget}
					 */
					var widget;

					widgetClass = Ext.ClassManager.getNameByAlias('widget.' + widgetXtype);

					if (widgetClass) {
						widget = backlog.items.items.filter(function (widget) {
							var widgetType = widget.getWidgetType && widget.getWidgetType();

							return (widget.xtype === widgetXtype && widgetType === widgetConfig.widgetType)
						})[0];

						if (!widget) {
							widget = {
								xtype: widgetXtype,
								widgetType: widgetConfig.widgetType,
								widgetContextData: widgetConfig.widgetContextData,
								viewParams: me.getViewParams()
							}
						}

						widget = col.add(widget);
						widget.layoutIdent = col.up().getLayoutType().layoutType;
						widget.viewRefreshFn = function () {
							me.items.items.forEach(function (col) {
								col.items.items.forEach(function (widget) {
									widget.fireEvent('onWidgetInit');
									widget.fireEvent('refresh');
								})
							})
						};
						me.viewRefreshFn = function () {
							me.items.items.forEach(function (col) {
								col.items.items.forEach(function (widget) {
									widget.fireEvent('onWidgetInit');
									widget.fireEvent('refresh');
								})
							})
						};
						widget.fireEvent('onWidgetInit');
						widget.fireEvent('refresh');
						if (widget.isXType('sdscAbstractWidget')) {
							widget.on('painted', function () {
								widget.getDialogList().forEach(function (dialog) {
									dialog.show();

									if (BC.Msg.isVisible()) {
										BC.Msg.getInstance().show();
									}
								})
							}, widget, { single: true });
						}
					} else {
						Ext.log("Missing " + 'widget.' + widgetXtype);
					}
				});
			});
		}
		this.updateColumnsLayoutCss()
	},

	updateColumnsLayoutCss: function () {
		this.items.items.slice().forEach(function (column, index, columns) {
			if (columns.length === 1 || columns.length === 2 && columns[0].isBacklog) {
				column.addCls('sdsc-single-layout-column');
				return
			}

			if (index === 0 && columns[1] && columns[1].isBacklog) {
				column.addCls('sdsc-single-layout-column');
				return
			}

			if (index === 0) {
				column.addCls('sdsc-first-layout-column');
				return
			}

			if (index === columns.length - 1) {
				column.addCls('sdsc-last-layout-column');
				return
			}

			if (index === 1 && columns[0].isBacklog) {
				column.addCls('sdsc-last-layout-column');
				return
			}

			if (index === 2 && columns[3] && columns[3].isBacklog) {
				column.addCls('sdsc-last-layout-column');
				return
			}

			if (index === 1 && columns[2] && columns[2].isBacklog) {
				column.addCls('sdsc-last-layout-column');
				return
			}

			column.addCls('sdsc-middle-layout-column')
		})
	},

	getBacklog: function () {
		var items = this.getItems(),
			itemsCount = items.length,
			backLog = this.backlog || this.getAt(itemsCount - 1) || {};

		if (!backLog.isBacklog) {
			backLog = this.add({
				xtype: 'container',
				width: 0,
				height: 0,
				hidden: true,
				isBacklog: true,
				cls: 'sdsc-widget-backlog'
			});

			this.backlog = backLog;
		}
		return backLog;
	},

	clearColumns: function () {
		var columnsToDelete = [];
		this.items.items.forEach(function (col) {
			if (col.xtype === 'container' && !col.isBacklog) {
				columnsToDelete.push(col);
			}
		});

		columnsToDelete.forEach(function (col) {
			col.destroy();
		})
	},

	moveWidgetsToBacklog: function () {
		var backLog = this.getBacklog();

		var itemsToMoveToBacklog = [];
		this.items.items.forEach(function (item) {
			if (!item.isBacklog) {
				if (item.xtype.indexOf('sdsc') === -1) {
					// loop column once more
					item.items.items.forEach(function (widget) {
						// let's assume that we are looping through sdsc widget
						itemsToMoveToBacklog.push(widget);
					});
				} else {
					// sdsc widget - put it to backlog
					itemsToMoveToBacklog.push(item);
				}
			}
		});

		backLog.add(itemsToMoveToBacklog);
	}
});