/**
 * Plugin enabling grid header filter functionality for BCiCarModelAttributeCellValueOTO.
 *
 * @author bretislav.kindl
 * @since 10.06.2024
 */
Ext.define('PSAFS.view.admin.model.plugin.CarModelSetGridHeaderFilterPlugin', {
	extend: 'Ext.AbstractPlugin',
	alias: 'plugin.bcCarModelSetGridHeaderFilterPlugin',

	requires: [
		'BC.i18n',
		'Ext.button.Button',
		'Ext.event.Event',
		'Ext.toolbar.Toolbar'
	],

	uses: [
		'BC.EnumMetadata',
		'BC.component.form.TextField',
		'Ext.form.field.Checkbox',
		'Ext.menu.Menu'
	],


	config: {
		store: null,

		/**
		 * @type {Boolean}
		 * @cfg {Boolean} [useEmptyValueFilter=false] - If `true`, empty value filtering will be enabled.
		 */
		useEmptyValueFilter: false,

		/**
		 * @cfg {Object} applyFilterButton configuration
		 */
		applyFilterButton: {},

		/**
		 * @cfg {Object} resetFilterButton configuration
		 */
		resetFilterButton: {}
	},

	filterOnEnter: true,

	filtering: false,

	isNullOperator: BC.EnumMetadata.comparisonOperator.constants.IS_NULL.name,

	updateStore: function (newStore, oldStore) {

		var me = this,
			listeners = { filterchange: me.onStoreFilterChange, scope: me };

		if (oldStore) {
			oldStore.un(listeners);
		}
		if (newStore) {
			newStore.on(listeners);
		}
	},

	onStoreFilterChange: function () {
		if (!this.filtering) {
			this.setValuesFromStore();
		}
	},

	init: function (grid) {

		var me = this,
			headerCt = grid.getHeaderContainer();

		me.setCmp(headerCt);
		me.setupFilterMenu(headerCt);
		me.setupCellMenu();

		grid.getFilter = function () {
			return me;
		};

		grid.on({
			reconfigure: me.onReconfigure,
			afterrender: me.onAfterRender,
			beforecellcontextmenu: me.beforeCellContextMenu,
			cellcontextmenu: me.onCellContextMenu,
			beforeDestroy: me.onBeforeDestroy,
			scope: me
		});


		//Items of filter toolbar
		var toolbarItems = [
			'-',
			Ext.apply({
				xtype: 'button',
				text: '',
				iconCls: 'bc-grid-gridHeaderFilter-apply-icon',
				handler: function () {
					me.setFilter(me.getFilters());
				}
			}, this.applyFilterButton),
			Ext.apply({
				xtype: 'button',
				text: '',
				iconCls: 'bc-grid-gridHeaderFilter-reset-icon',
				handler: function () {
					me.clearValues();
					//removing special empty filter
					if (me.getUseEmptyValueFilter()) {
						var fields = me.fields.map,
							pn, filterItem;
						for (pn in fields) {
							if (fields.hasOwnProperty(pn)) {
								filterItem = fields[pn];
								if (filterItem.operator === me.isNullOperator) {
									filterItem.operator = null;
									filterItem.setValue(null);
									filterItem.setEmptyText('');
									//filterItem.setReadOnly(false);
								}
							}
						}
					}
					me.setFilter(me.getFilters());
				}
			}, this.getResetFilterButton())
		];


		var tt = grid.getDockedItems('toolbar[dock="top"]');

		if (tt.length > 0) {
			// Insert last before the `fill`...
			// In case there is no `fill` the index is `-1`. This means the insert method will insert the items last.
			var i = tt[0].items.findIndexBy(function (item) {
				return item.isFill;
			});
			tt[0].insert(i, toolbarItems);
		} else {
			Ext.raise('No toolbar to insert to!\n You may use bcGridToolbarUiPlugin to fix this problem.');
			return;
		}
	},

	setupFilterMenu: function (headerCt) {

		var me = this;

		//original function override (see comments in function)
		var origGetMenuItems = headerCt.getMenuItems;
		headerCt.getMenuItems = function () {

			var menuItems = origGetMenuItems.apply(this, arguments),
				gridStore = this.grid.getStore();

			//add button for clear sorting
			if (headerCt.sortable) {
				menuItems.push({
					itemId: 'cancelSort',
					text: BC.i18n.text.common.btn.removeSorting.LABEL,
					handler: function () {
						gridStore.sorters.clear();
						headerCt.setSortState();
						gridStore.load();
					}
				});
			}

			// HPTASK MPR: Don't add this when there is no filter
			//add button for applying empty filter value
			menuItems.push({
				xtype: "checkbox",
				height: 28,
				itemId: 'emptyValue',
				boxLabel: BC.i18n.text.common.btn.emptyValueFiltering.LABEL,
				handler: function () {
					if (this.getValue()) {
						this.up().down('#notEmptyValue').setValue(false)
					}
					var activeHeader = headerCt.getMenu().activeHeader;
					if (activeHeader) {
						var filterItem = me.fields.map[activeHeader.dataIndex];
						if (this.getValue() !== true) {
							filterItem.operator = null;
							filterItem.setValue(null);
							filterItem.getEl().setVisible(true);
							filterItem.setEmptyText('');
							//filterItem.setReadOnly(false);
						} else {
							filterItem.setValue(null);
							filterItem.operator = me.isNullOperator;
							filterItem.setEmptyText(BC.i18n.text.common.btn.emptyValueFiltering.LABEL);
							//filterItem.setReadOnly(true);
						}
						activeHeader.updateLayout();
					}
				}
			});
			menuItems.push({
				xtype: "checkbox",
				height: 28,
				itemId: 'notEmptyValue',
				boxLabel: BC.i18n.text.common.btn.notEmptyValueFiltering.LABEL,
				handler: function () {
					if (this.getValue()) {
						this.up().down('#emptyValue').setValue(false)
					}
					var activeHeader = headerCt.getMenu().activeHeader;
					if (activeHeader) {
						var filterItem = me.fields.map[activeHeader.dataIndex];
						if (this.getValue() !== true) {
							filterItem.operator = null;
							filterItem.logicalOperator = null;
							filterItem.setValue(null);
							filterItem.setEmptyText('');
							//filterItem.setReadOnly(false);
						} else {
							filterItem.setValue(null);
							filterItem.operator = me.isNullOperator;
							filterItem.logicalOperator = BC.EnumMetadata.logicalOperator.constants.NOT.name;
							filterItem.setEmptyText(BC.i18n.text.common.btn.notEmptyValueFiltering.LABEL);
							//filterItem.setReadOnly(true);

						}
						activeHeader.updateLayout();
					}
				}
			});
			return menuItems;
		};

		//original function override (see comments in function)
		headerCt.showMenuBy = Ext.Function.createSequence(headerCt.showMenuBy, function (clickEvent, t, header) {

			var menu = headerCt.getMenu(),
				cancelSortItem = menu.down('#cancelSort'),
				emptyValueItem = menu.down('#emptyValue'),
				notEmptyValueItem = menu.down('#notEmptyValue'),
				useEmptyValueFilter = me.getUseEmptyValueFilter();

			if (cancelSortItem) {
				// disable/enable cancel sort item when sortable is set to disabled/enabled
				cancelSortItem[header.sortable ? 'enable' : 'disable']();
			}

			//We need actualize activeHeader before calling "emptyValueItem.setValue" because it used the variable
			menu.activeHeader = menu.ownerButton = header;
			if (emptyValueItem) {
				// hide/show empty value item when function is/n't supported
				var field = me.fields.map[header.dataIndex];
				if (field && field.operator === me.isNullOperator) {
					//initialization
					if (useEmptyValueFilter) {
						emptyValueItem.setValue(field.logicalOperator !== BC.EnumMetadata.logicalOperator.constants.NOT.name);
					} else {
						emptyValueItem.setValue(false);
					}
					notEmptyValueItem.setValue(field.logicalOperator === BC.EnumMetadata.logicalOperator.constants.NOT.name);
				} else {
					emptyValueItem.setValue(false);
					notEmptyValueItem.setValue(false);
				}

				emptyValueItem[field && useEmptyValueFilter ? 'show' : 'hide']();
				notEmptyValueItem[field && useEmptyValueFilter ? 'show' : 'hide']();
			}
		});
	},

	setupCellMenu: function () {

		var me = this,
			// this cant be part of the browse items (broken layout) -> we have to destroy it manually!
			menu = me.menu = Ext.create('Ext.menu.Menu', {
				items: [{
					text: BC.i18n.text.common.grid.menu.copyToFilter.TEXT,
					handler: function () {
						if (Ext.isObject(menu.filter.value) && menu.filter.value.hasOwnProperty("value")) {
							me.fields.map[menu.filter.property].setValue(menu.filter.value.value);
						} else {
							me.fields.map[menu.filter.property].setValue(menu.filter.value);
						}
					}
				}, {
					text: BC.i18n.text.common.grid.menu.copyToFilterAndApply.TEXT,
					handler: function () {
						if (Ext.isObject(menu.filter.value) && menu.filter.value.hasOwnProperty("value")) {
							me.fields.map[menu.filter.property].setValue(menu.filter.value.value);
						} else {
							me.fields.map[menu.filter.property].setValue(menu.filter.value);
						}
						me.setFilter(me.getFilters());
					}
				}]
			});

	},

	beforeCellContextMenu: function (view, td, cellIndex, record, tr, rowIndex, e, eOpts) {
		if (view.getGridColumns()[e.position.colIdx].suppressFilterContextMenu) {
			return false;
		}
	},

	onCellContextMenu: function (view, cell, cellIndex, record, row, rowIndex, event) {

		var column = view.getHeaderByCell(cell),
			menu = this.menu,
			value;

		if (menu && column.filter && 'rownumberer' !== column.xtype && 'bcRowNumbererColumn' !== column.xtype && 'rowexpander' !== column.xtype) {
			value = record.get(column.dataIndex);
			if (column.filter.filterValueIndex) {
				value = value[column.filter.filterValueIndex];
			}
			menu.filter = {
				property: column.dataIndex,
				value: value
			};
			menu.showAt.apply(menu, event.getXY());
			event.stopEvent();
		}
	},

	wireFieldEvents: function (field, column) {

		var me = this;

		field.filteredColumn = column;
		field.on({
			click: {
				element: 'el',
				fn: function (e) {
					e.stopPropagation();
				}
			},
			keydown: {
				element: 'el',
				fn: function (e) {
					e.stopPropagation();
				}
			},
			// We have to do this because of weird mouseover event wiring in Ext.grid.header.Container
			mouseover: {
				element: 'el',
				scope: column,
				fn: function (e) {
					if (this.onTitleMouseOver && this.titleEl) {
						this.onTitleMouseOver(e, this.titleEl.dom);
					}
					//e.stopPropagation();
				}
			}
		});
		if (me.filterOnEnter) {
			field.on({ specialkey: me.onSpecialKey, scope: me });
		}

		column.filterField = field;
		column.on({
			resize: function (_, width) {
				this.setWidth(width);
			},
			destroy: function () {
				this.destroy();
			},
			scope: field
		});
	},

	createFields: function () {

		var me = this,
			fields = { map: {}, length: 0 },
			gridColumns = me.getCmp().getGridColumns(),
			i = gridColumns.length;

		while (i--) {

			var col = gridColumns[i],
				field = col.filter;

			if (!field) {
				continue;
			}

			//shortcut for creating TextField with the help setting true.
			if (field === true) {
				field = { xtype: 'bcTextField', dataType: 'String' };
			} else if (Ext.isString(field)) {
				field = { xtype: field, dataType: 'auto' };
			} else if (!field.isComponent) {
				field = Ext.applyIf(field, { xtype: 'bcTextField', dataType: 'String' });
			}

			// Since the field is not a part of the component chain, we need to tell it who its owner is.
			// This is crucial for data binding!
			field.ownerCt = col;
			field = Ext.widget(field);
			me.wireFieldEvents(field, col);

			fields[fields.length++]
				= fields.map[col.dataIndex || field.getName() || field.getItemId()]
				= field;
		}

		return fields;
	},

	getFilters: function () {
		var me = this,
			result = [],
			fieldMap = me.fields.map;

		for (var name in fieldMap) {
			if (fieldMap.hasOwnProperty(name)) {
				var field = fieldMap[name],
					value = field.getSubmitValue(),
					operator = field.operator;
				//isNegative = (field.logicalOperator === BC.EnumMetadata.logicalOperator.constants.NOT.name);
				if (value && operator === me.isNullOperator) {
					operator = null;
					field.operator = null;
					field.logicalOperator = null;
					field.setEmptyText('');
				}

				if (!Ext.isEmpty(value) || operator === me.isNullOperator) {
					var filter = {
						property: name,
						operator: operator,
						logicalOperator: field.logicalOperator,
						value: value,
						dataType: field.dataType
					};
					if (!Ext.isEmpty(field.filterFn)) {
						filter.filterFn = field.getFilterFn();
					}
					result.push(filter);
				}
			}
		}

		return result;
	},

	setFilter: function (filter, suppressLoad) {

		var me = this,
			store = me.getStore();

		me.filtering = true;
		if (Ext.isArray(filter)) {

			if (store.proxy.type === 'memory') {
				store.clearFilter(suppressLoad || filter.length > 0);
				store.addFilter(filter);
			} else {
				store.clearFilter(suppressLoad || filter.length > 0);
				store.addFilter(filter, suppressLoad);

				// When is the filter empty we need to "re"load a data ( refresh grid after clicked ENTER over empty input )
				if (filter.length === 0) {
					store.load();
				}
			}
		} else if (!Ext.isEmpty(filter.value)) {
			store.addFilter(filter, suppressLoad);
		} else {
			store.removeFilter(filter.property, suppressLoad);
		}
		me.filtering = false;
	},

	clearValues: function () {

		var me = this,
			i = (me.fields && me.fields.length) || 0,
			store = me.getStore();

		if (store.proxy.type === 'memory') {
			store.clearFilter();
		}
		while (i--) {
			var field = me.fields[i];
			field.suspendEvents(false);
			field.setValue(null);
			//field.operator(null);
			field.resetOriginalValue();
			field.resumeEvents();
		}

		// loading all rows back
		//this.setFilter(me.getFilters());
	},

	setValuesFromStore: function () {

		var me = this,
			store = me.getStore();

		me.clearValues();

		if (store && me.fields) {

			var filters = store.getFilters(),
				fieldMap = me.fields.map;

			filters.each(function (filter) {

				if (!Ext.isObject(filter)) {
					return;
				}

				var property = (filter.getProperty && filter.getProperty()) || filter.property,
					operator = (filter.getOperator && filter.getOperator()) || filter.operator || '',
					value = Ext.isFunction(filter.getValue) ? filter.getValue() : filter.value;

				var field = fieldMap[property];
				if (field) {
					if (field.setOperator) {
						field.setOperator(operator);
					}

					if (operator && value && operator !== 'EQUALS') {
						value.text = operator + ' ' + value.text;
					}

					if (BC.EnumMetadata.comparisonOperator.constants.IS_NULL.name === operator) {
						field.setValue(null);
						field.operator = operator;

						if (filter.logicalOperator && filter.logicalOperator === BC.EnumMetadata.logicalOperator.constants.NOT.name) {
							field.setEmptyText(BC.i18n.text.common.btn.notEmptyValueFiltering.LABEL);
							field.logicalOperator = filter.logicalOperator;
						} else {
							field.setEmptyText(BC.i18n.text.common.btn.emptyValueFiltering.LABEL);
						}
					}

					field.setValue(value);
					filter.dataType = field.dataType;
				}
			});
		}
	},

	renderFilters: function () {

		var me = this,
			i = me.fields.length,
			renderFn = function (f, c) {
				var adjustTitleEl = function () {
					c.titleEl.setHeight('calc(100% - ' + f.getHeight() + 'px)');
				};
				f.setWidth(c.getWidth());
				f.render(c.el);
				if (c.titleEl && c.titleEl.setHeight) {
					// Fixate the height so the filter doesn't get pushed out of header boundaries
					// The titleEl is always as high as column header diminished by filter field height
					adjustTitleEl();
					f.on({
						hide: adjustTitleEl,
						show: adjustTitleEl
					});
				}
			},
			field, col;

		while (i--) {

			field = me.fields[i];
			col = field.filteredColumn;

			if (col.hidden) {
				col.on({
					show: renderFn.bind(col, field),
					single: true
				})
			} else {
				renderFn(field, col);
			}
		}
	},

	onAfterRender: function () {

		var me = this;
		Ext.suspendLayouts();
		me.fields = me.createFields();
		me.renderFilters();
		Ext.resumeLayouts();
	},

	onReconfigure: function (grid, store, columns) {

		var me = this;

		if (columns) {
			var i = (me.fields && me.fields.length) || 0;
			Ext.suspendLayouts();
			while (i--) {
				me.fields[i].destroy();
			}
			me.fields = me.createFields();
			me.renderFilters();
			Ext.resumeLayouts();
			me.getCmp().updateLayout();
		}

		if (store) {
			me.setStore(store);
		}

		me.setValuesFromStore();
	},

	onSpecialKey: function (field, e) {
		var me = this,
			selectedRecord = null;

		// fix: JSLIB-320 BrowseGrid: Filter doesn't work when locking is active
		if (this.getCmp().grid) {
			selectedRecord = this.getCmp().grid.getSelection();
		}
		if (this.getCmp().lockable) {
			selectedRecord = this.getCmp().lockable.getSelection();
		}
		// fix: end

		if (Ext.event.Event.ENTER !== e.getKey()) {
			return;
		}
		if (e.ctrlKey) {
			if (!Ext.isEmpty(selectedRecord)) {
				if (field.operator) {
					field.operator = '';
				}
				field.setValue(selectedRecord[0].get(field.filteredColumn.dataIndex));
			}
		} else if (field.isValid()) {
			me.setFilter(me.getFilters());
		}
	},

	onBeforeDestroy: function () {
		var menu = this.menu;
		if (menu) {
			menu.destroy();
		}
	}
});