/**
 * MainTabPanel
 *
 * @author Sreeraj Rajappan
 * @since 16-11-2018
 */
Ext.define('SDSC.component.view.main.MainBodyBar', {
		extend: 'Ext.carousel.Carousel',
		alias: 'widget.sdscMainBodyBar',

		requires: [
			'Ext.util.Base64',
			'SDSC.view.component.main.MainContainerController'
		],

		controller: 'sdscMainContainerController',
		singleton: true,
		cls: 'sdsc-main-body-bar',

		config: {
			/**
			 * Defines max number of items that can be instantiated at the same time
			 */
			itemLimit: 10
		},

		beforeInitialize: function () {
			this.callParent(arguments);

			var me = this;

			this.element.un({
				// resize: 'onSizeChange',
				dragstart: 'onDragStart',
				drag: 'onDrag',
				dragend: 'onDragEnd',
				dragcancel: 'onDragEnd',
				scope: me
			});

			if (Ext.isIE) {
				// hack for IE: otherwise IE shows only each 3rd view
				this.setBufferSize(0);
			}
		},

		indicator: false,
		flex: { grow: 1 },

		listeners: {
			layoutReconfigure: 'onLayoutReconfigure',
			beforeactiveItemchange: function (sender, value, oldValue) {
				if (value) {
					sender.suspendEvent('beforeactiveItemchange');
					value.setHidden(false);
					sender.setActiveItem(value);
					sender.resumeEvent('beforeactiveItemchange');
				}
				if (oldValue) {
					oldValue.setHidden(true);
				}
			}
		},

		onAfterRender: function () {
			this.fix_for_ext_7_2();
			this.activateView.apply(this, this.routeArgs);
			delete this.routeArgs;
		},

		/**
		 * Activate requested view with his context
		 * - if give view         exists than it is activated only
		 * - if give view doesn't exist  than it is instantiated and activated
		 * - if this.items.size is greater than {@link #itemLimit} then the first item is removed
		 *
		 * @param {Object}  viewType  item of SDSC.EnumMetadata.view.ViewType
		 * @return {Object} just activated view
		 */
		activateView: function (viewType, encodedParams, defaultData) {
			if (!this.rendered) {
				this.routeArgs = arguments;
				this.on('painted', this.onAfterRender, this, { single: true });
				return
			}

			var viewParams = encodedParams ? Ext.JSON.decode(Ext.util.Base64.decode(encodedParams)) : null,
				i, itemRemoved, item = null;

			for (i = 0; i < this.items.items.length; i++) {
				item = this.getAt(i);
				var refreshConfigurationOnShow = item.getRefreshConfigurationOnShow && item.getRefreshConfigurationOnShow();

				if (!refreshConfigurationOnShow && item && viewType && item.getViewType && item.getViewType() && viewType.name === item.getViewType().name && Ext.Object.equals(viewParams, item.getViewParams())) {
					item.viewRefreshFn();
					break;
				}
				item = null;
			}

			if (!item || (item && item.getRefreshConfigurationOnShow())) {
				item = this.add({
					xtype: 'sdsc' + viewType.viewName,
					viewName: viewType.name,
					viewParams: viewParams
				});

				this.setChildRendered(true, item);
			}

			item.setLastActivation(new Date());
			this.setActiveItem(item);

			// If the itemLimit is reached then there is removed item that was no longer used (with the lowest lastActivation timestamp)
			// items can be array or MixedCollection
			if (Ext.isArray(this.items.items)) {
				var items = this.items.items;
				if (items.length > this.getItemLimit()) {
					for (i = 0; i < items.length; i++) {
						if (items[i].getLastActivation() < item.getLastActivation()) {
							item = items[i];
						}
					}
					itemRemoved = true;
					this.remove(item);
				}
			}

			if (Ext.isObject(this.items.items)) {
				var items = this.items.items,
					count = items.getCount();

				if (count > this.getItemLimit()) {
					for (i = 0; i < items.length; i++) {
						if (items.getAt(i).getLastActivation() < item.getLastActivation()) {
							item = items.getAt(i);
						}
					}

					itemRemoved = true;
					this.remove(item);
				}
			}

			// check if item was not destroyed
			if (!itemRemoved) {
				// using this. down directly to 'sdscMainNavigationBar' throws error candidate.isXType is not a function
				// https://www.sencha.com/forum/showthread.php?307209-candidate-isXType-is-not-a-function
				// this.up('sdscMain').down('sdscMainNavigationBar').fireEvent('viewActivated', { viewType: viewType, viewParams: viewParams });

				this.up('sdscMain').down('[cls=main-navigation-bar]').fireEvent('viewActivated', {
					viewType: viewType,
					viewParams: viewParams
				});
			}

			return item;
		},

		/**
		 * In ExtJs 7.2 there has been changed/improved the calculation of component's visibility ("whenVisible" do something)
		 * It leads to situation that all lists (lists, grids, combobox's dropdowns) do not render its data/items/rows
		 * because carousel's "carouselItems" have property "rendered" set to false
		 * @see SEASC-1667
		 *
		 * This fix sets all carousel.carouselItems rendered=true
		 *
		 * @private
		 */
		fix_for_ext_7_2: function () {
			for (let i = 0; i < this.carouselItems.length; i++) {
				this.carouselItems[i].rendered = true;
			}
		}

	},

	function () {
		SDSC.MainBodyBar = this;
	}
);