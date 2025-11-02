/**
 * Slot machine panel
 *
 * @author simon.kohout
 * @since 21.07.2017
 */
Ext.define('SDSC.component.slotmachine.SlotMachinePanel', {
	extend: 'Ext.Panel',
	alias: 'widget.sdscSlotMachinePanel',

	requires: [
		'Ext.layout.container.HBox'
	],

	mixins: ['SDSC.mixin.SkinMixin'],

	publishes: {
		run: true,
		drumStopping: true
	},

	bodyStyle: 'background:transparent;',

	config: {
		/**
		 * @cfg {Boolean} slot machine run
		 */
		run: false,

		/**
		 * @cfg {Boolean}
		 */
		drumStopping: false,

		/**
		 * @cfg {Number} delay of slot machine start (used for sync with lever) i ms
		 */
		slotMachineStartDelay: 0
	},

	layout: {
		type: 'hbox',
		align: 'stretch'
	},


	/**
	 * @private
	 */
	getDrums: function () {
		var me = this,
			drums = me.query('sdscDrum');
		return drums;
	},


	startSlotMachine: function (drums) {
		var me = this,
			delay = me.getSlotMachineStartDelay(),
			startFunction = function () {
				for (var i = 0; i < drums.length; i++) {
					var drum = drums[i];
					if (!drum.isRunning()) {
						drum.start();
					}
				}
				if (me.getDrumStopping()) {
					me.stopNextDrum();
				}
			};

		if (!delay) {
			startFunction();
		} else {
			Ext.Function.createDelayed(function () {
				startFunction();
			}, delay)();
		}


	},

	updateRun: function (run) {
		if (!this.rendered) {
			this.on({ afterrender: this.updateRun.bind(this, run), single: true });
			return;
		}

		var me = this,
			drums = me.getDrums();

		if (!drums) {
			return;
		}

		if (run === true) {
			me.startSlotMachine(drums);
		} else {
			for (var i = 0; i < drums.length; i++) {
				var drum = drums[i],
					publishState = false;
				if (drum.isRunning()) {
					drum.setStop(true);
					publishState = true;
				}
				if (publishState) {
					me.publishState('drumStopping', true);
				}
			}
		}
	},

	updateDrumStopping: function (drumStopping) {
		if (drumStopping === true) {
			this.stopNextDrum();
		}
	},

	stopNextDrum: function () {
		var me = this,
			drums = me.getDrums();

		for (var i = 0; i < drums.length; i++) {
			var drum = drums[i];
			if (drum.isRunning() && !drum.getStop()) {
				drum.setStop(true);

				return;
			}
		}
	},

	listeners: {
		add: function (cmp, item) {

			if (item.isXType('sdscDrum')) {
				item.on('spinStart', function () {
					cmp.publishState('run', true);
				});

				item.on('spinStop', function () {

					var drums = cmp.getDrums(),
						runningDrumCount = 0,
						stoppingDrumCount = 0;


					for (var i = 0; i < drums.length; i++) {
						var drum = drums[i];
						if (drum.isRunning()) {
							runningDrumCount++;
							stoppingDrumCount = drum.getStop() ? stoppingDrumCount + 1 : stoppingDrumCount;
						}
					}

					if (runningDrumCount === 0) {
						cmp.publishState('run', false);
						cmp.fireEvent('slotMachineStop');
					}
					if (stoppingDrumCount === 0) {
						cmp.publishState('drumStopping', false);
					}
				})
			}

		}
	}


});