/**
 * Drum component
 *
 * @author simon.kohout
 * @since 19.07.2017
 */
Ext.define('SDSC.component.slotmachine.Drum', {
	extend: 'Ext.Container',
	alias: 'widget.sdscDrum',

	requires: [
		'Ext.container.Container',
		'Ext.layout.container.VBox'
	],

	uses: [
		'BC.utils.CommonUtils'
	],

	layout: {
		type: 'vbox'
	},

	config: {
		stop: false,
		activeIndex: 0,
		resultIndex: 0,
		imageIdList: undefined,
		spinCountBeforeSlowing: 2
	},

	delay: 100,
	fastCls: 'slotMachineBlurFast',
	normalCls: 'slotMachineBlurMedium',
	slowCls: 'slotMachineBlurSlow',
	turtleCls: 'slotMachineBlurTurtle',
	drumHeight: 100,
	drumWidth: 100,

	//style: 'background-color: #fff;',

	items: [{
		xtype: 'container',
		itemId: 'drum',
		layout: {
			type: 'vbox',
			align: 'stretch'
		}
	}],

	/**
	 * @event spinStart spin started
	 */

	/**
	 * @param {Integer} image index
	 * @event spinStop spin stopped
	 */

	/**
	 * @private
	 */
	imageCount: 0,

	/**
	 * @private
	 */
	running: false,

	/**
	 * Indicates what blur effect should be use . svgBlur=true is necessary for IE11/10 browsers
	 */
	svgBlur: Ext.isIE11 || Ext.isIE10,


	isRunning: function () {
		return this.running;
	},

	applyActiveIndex: function (activeIndex) {
		if (this.isRunning() === false) {
			return activeIndex;
		}
	},

	updateActiveIndex: function (newIndex, oldIndex) {
		if (!this.rendered) {
			this.on({ afterrender: this.updateActiveIndex.bind(this, newIndex, oldIndex), single: true });
			return;
		}

		this.recalculateDrumPosition(this.down('#drum'), newIndex);

	},

	recalculateDrumPosition: function (drum, index) {
		var me = this,
			oldY = me.getEl().getY() - me.drumHeight * index,
			newY = me.resolvePositionOfItem(oldY, index, index);

		me.down('#drum').setY(newY);
	},

	updateImageIdList: function (idList) {
		if (!this.rendered) {
			this.on({ afterrender: this.updateImageIdList.bind(this, idList), single: true });
			return;
		}

		var me = this,
			drum = me.down('#drum'),
			height = me.drumHeight;


		me.setHeight(height);

		BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
			drum.removeAll(true);
			me.imageCount = 0;

			if (!Ext.isArray(idList) || idList.length === 0) {
				return;
			}

			for (var i = 0; i < idList.length; i++) {
				var imageId = idList[i];
				me.addImage(drum, imageId);
				me.imageCount++;
			}

			// add fake last image
			me.addImage(drum, idList[0]);

		});

	},

	/**
	 * @private
	 *
	 * @param drum drum cmp
	 * @param imageId image id
	 */
	addImage: function (drum, imageId) {
		var me = this,
			height = me.drumHeight,
			width = me.drumWidth,
			svg = me.svgBlur;

		if (svg === true) {
			drum.add({
				xtype: 'box',
				autoEl: 'div',
				height: height,
				width: width,
				html:
				'<svg width="' + width + '" height="' + height + '">' +
				'<defs>' +
				'<filter id="' + this.resolveSvgFilterId() + '">' +
				'<feGaussianBlur stdDeviation="0" />' +
				'</filter>' +
				'</defs>' +
				'<image xlink:href="system/readImage.downmedia?imageId=' + imageId + '" width="' + width + '" height="' + height + '" filter="url(#' + this.resolveSvgFilterId() + ')"></image>\n' +
				'</svg>'
			});
		} else {
			drum.add({
				xtype: 'box',
				autoEl: 'div',
				height: height,
				width: width,
				style: {
					backgroundImage: 'url(system/readImage.downmedia?imageId=' + imageId + ')',
					backgroundSize: '100% 100%'
				}
			});
		}
	},

	removeEffects: function (drum) {
		var me = this,
			el = drum.getEl();

		me.resolveBlur(null, drum);

		el.removeCls(me.turtleCls);
		el.removeCls(me.slowCls);
		el.removeCls(me.normalCls);
		el.removeCls(me.fastCls);
		me.resolveDrumMask(false);
	},

	resolveSvgFilterId: function () {
		return this.svgBlur ? 'blurTest-' + this.getId() : '';
	},

	resolveBlur: function (blurCls, drum) {
		var el = drum.getEl();

		if (this.svgBlur) {
			var blurLvl = 0;
			if (blurCls === this.fastCls) {
				blurLvl = 5;
			} else if (blurCls === this.normalCls) {
				blurLvl = 3;
			}
			else if (blurCls === this.slowCls) {
				blurLvl = 2;
			}
			else if (blurCls === this.turtleCls) {
				blurLvl = 1;
			}

			Ext.select('#' + this.resolveSvgFilterId() + ' feGaussianBlur', null, drum.getEl()).set({ stdDeviation: blurLvl })
		}
		if (blurCls) {
			el.addCls(blurCls);
		}
	},

	/* HPTASK simon.kohout 10.08.2017 12:06 remove? */
	resolveDrumMask: function (showMask) {
		var value = showMask ? ' -webkit-gradient(linear, left top, left bottom, color-stop(0%, rgba(0, 0, 0, 0)), color-stop(25%, rgba(0, 0, 0, 1)), color-stop(75%, rgba(0, 0, 0, 1)), color-stop(100%, rgba(0, 0, 0, 0)))' : '';

		this.setStyle('-webkit-mask-image', value);
	},

	resolveDelayFromSpins: function getDelayFromSpins(drum, spins) {
		var me = this,
			itemCount = me.imageCount,
			relativeSpins = spins / itemCount,
			delay = this.delay,
			cls;

		me.removeEffects(drum);

		delay /= relativeSpins;

		if (relativeSpins <= 0.25) {
			cls = me.turtleCls;
		} else if (relativeSpins <= 0.5) {
			cls = me.slowCls;
		} else if (relativeSpins <= 0.75) {
			cls = me.normalCls;
		} else {
			cls = me.fastCls;
		}
		me.resolveBlur(cls, drum);

		return delay;
	}
	,

	resolvePositionOfItem: function (currentY, currentIndex, index) {
		var d = currentIndex - index,
			height = this.drumHeight;

		return currentY + d * height;


	},

	resolveAnimationStep: function (drum, currentIndex, spinCountBeforeSlowing) {
		var me = this,
			itemCount = me.imageCount,
			stop = me.getStop(),
			index = currentIndex,
			y = me.getEl().getY() - me.drumHeight * currentIndex,
			duration = me.delay,
			spinCount = spinCountBeforeSlowing;


		if (currentIndex === itemCount) {
			index = 0;
			y = me.resolvePositionOfItem(y, currentIndex, index);
		}

		if (stop) {
			var result = me.getResultIndex();

			if (index % itemCount === result) {
				spinCount += -1;
				if (spinCount <= 0) {
					me.onStop(drum, index);
					return;
				}
			} else if (spinCount <= 1) {
				var maxIndex = itemCount - 1,
					delta = maxIndex - index + result,
					remainingSpins = delta % itemCount + 1;
					duration = me.resolveDelayFromSpins(drum, remainingSpins);
			}
		}

		var nextPosition = me.resolvePositionOfItem(y, index, index + 1);
		me.animateStep(drum, index + 1, y, nextPosition, duration, spinCount);
	}
	,

	animateStep: function (drum, nextIndex, start, end, duration, spinCount) {

		var me = this,
			el = drum.getEl();

		el.animate(
			{
				from: {
					y: start
				},
				to: {
					y: end
				},
				duration: duration,
				easing: 'linear',
				listeners: {
					afteranimate: function () {
						me.resolveAnimationStep(drum, nextIndex, spinCount);
					}
				}
			}
		);
		el.syncFx();

	}
	,

	onStop: function (drum, index) {
		var me = this;

		me.removeEffects(drum);
		me.running = false;

		me.recalculateDrumPosition(drum, index);
		me.setActiveIndex(index);

		me.fireEvent('spinStop', index);
	}
	,

	start: function () {

		if (this.isRunning()) {
			return;
		}

		var me = this,
			drum = me.down('#drum'),
			activeIndex = me.getActiveIndex();
		me.resolveBlur(me.fastCls, drum);
		me.resolveDrumMask(true);

		me.running = true;
		me.stop = false;

		me.fireEvent('spinStart');

		me.resolveAnimationStep(drum, activeIndex, me.getSpinCountBeforeSlowing());
	}
	,

	initComponent: function () {
		this.callParent(arguments);

		var me = this,
			drum = me.down('#drum');

		drum.on('move', function () {
			if (me.isRunning()) {
				return;
			}
			me.recalculateDrumPosition(drum, me.getActiveIndex());
		})
	}

})
;