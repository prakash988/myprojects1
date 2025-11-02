/**
 * Ext.chart.axis.sprite.Axis override to support tooltips
 *
 * @author bretislav.kindl
 * @since 30.06.2021
 */
Ext.define('SDBP.overrides.Axis', {
	override: 'Ext.chart.axis.sprite.Axis',

	requires: [
		'Ext.draw.Draw',
		'Ext.draw.Matrix',
		'Ext.tip.ToolTip'
	],

	renderLabels: function (surface, ctx, layoutContext, clipRect) {
		var me = this,
			attr = me.attr,
			halfLineWidth = 0.5 * attr.lineWidth,
			docked = attr.position,
			matrix = attr.matrix,
			textPadding = attr.textPadding,
			xx = matrix.getXX(),
			dx = matrix.getDX(),
			yy = matrix.getYY(),
			dy = matrix.getDY(),
			thickness = 0,
			majorTicks = layoutContext.majorTicks,
			tickPadding = Math.max(attr.majorTickSize, attr.minorTickSize) + attr.lineWidth,
			isBBoxIntersect = Ext.draw.Draw.isBBoxIntersect,
			label = me.getLabel(),
			font,
			labelOffset = me.getLabelOffset(),
			lastLabelText = null,
			textSize = 0,
			textCount = 0,
			segmenter = layoutContext.segmenter,
			renderer = me.getRenderer(),
			axis = me.getAxis(),
			title = axis.getTitle(),
			titleBBox = title && title.attr.text !== '' && title.getBBox(),
			labelInverseMatrix,
			lastBBox = null,
			bbox, fly, text, titlePadding,
			translation, gaugeAngles, angle;

		if (majorTicks && label && !label.attr.hidden) {
			font = label.attr.font;

			if (ctx.font !== font) {
				ctx.font = font;
			} // This can profoundly improve performance.

			label.setAttributes({ translationX: 0, translationY: 0 }, true);
			label.applyTransformations();
			labelInverseMatrix = label.attr.inverseMatrix.elements.slice(0);

			switch (docked) {
				case 'left':
					titlePadding = titleBBox ? titleBBox.x + titleBBox.width : 0;

					switch (label.attr.textAlign) {
						case 'start':
							translation = surface.roundPixel(titlePadding + dx) - halfLineWidth;

							break;

						case 'end':
							translation = surface.roundPixel(clipRect[2] - tickPadding + dx) -
								halfLineWidth;
							break;

						default: // 'center'
							translation =
								surface.roundPixel(titlePadding + (clipRect[2] - titlePadding -
									tickPadding) / 2 + dx) - halfLineWidth;
					}

					label.setAttributes({
						translationX: translation
					}, true);

					break;

				case 'right':
					titlePadding = titleBBox ? clipRect[2] - titleBBox.x : 0;

					switch (label.attr.textAlign) {
						case 'start':
							translation = surface.roundPixel(tickPadding + dx) + halfLineWidth;

							break;

						case 'end':
							translation = surface.roundPixel(clipRect[2] - titlePadding + dx) +
								halfLineWidth;

							break;

						default: // 'center'
							translation =
								surface.roundPixel(tickPadding + (clipRect[2] - tickPadding -
									titlePadding) / 2 + dx) + halfLineWidth;
					}

					label.setAttributes({
						translationX: translation
					}, true);

					break;

				case 'top':
					titlePadding = titleBBox ? titleBBox.y + titleBBox.height : 0;

					label.setAttributes({
						translationY: surface.roundPixel(titlePadding + (clipRect[3] -
							titlePadding - tickPadding) / 2) -
							halfLineWidth
					}, true);

					break;

				case 'bottom':
					titlePadding = titleBBox ? clipRect[3] - titleBBox.y : 0;

					label.setAttributes({
						translationY: surface.roundPixel(tickPadding + (clipRect[3] - tickPadding -
							titlePadding) / 2) + halfLineWidth
					}, true);

					break;

				case 'radial' :
					label.setAttributes({
						translationX: attr.centerX
					}, true);
					break;

				case 'angular':
					label.setAttributes({
						translationY: attr.centerY
					}, true);
					break;

				case 'gauge':
					label.setAttributes({
						translationY: attr.centerY
					}, true);
					break;
			}

			// TODO: there are better ways to detect collision.
			if (docked === 'left' || docked === 'right') {
				var yCoordianetes = [];//====== TOOLTIP CHANGE ======
				me.iterate(majorTicks, function (position, labelText, i) {
					if (labelText === undefined) {
						return;
					}

					if (renderer) {
						text = Ext.callback(renderer, null,
							[axis, labelText, layoutContext, lastLabelText],
							0, axis);
					} else {
						text = segmenter.renderer(labelText, layoutContext, lastLabelText);
					}

					lastLabelText = labelText;
					label.setAttributes({
						text: String(Ext.isObject(text) ? text.value : text),//====== TOOLTIP CHANGE ======
						translationY: surface.roundPixel(position * yy + dy)
					}, true);

					label.applyTransformations();
					thickness = Math.max(thickness, label.getBBox().width + tickPadding);

					fly = Ext.draw.Matrix.fly(label.attr.matrix.elements.slice(0));
					bbox = fly.prepend.apply(fly, labelInverseMatrix).transformBBox(
						label.getBBox(true)
					);

					if (lastBBox && !isBBoxIntersect(bbox, lastBBox, textPadding)) {
						return;
					}

					surface.renderSprite(label);
					lastBBox = bbox;
					textSize += bbox.height;
					textCount++;
// ============================================ TOOLTIPS START ========================================================
					yCoordianetes.push({
						y: label.getBBoxCenter()[1] + bbox.height / 2,
						tooltip: text.tooltip
					});
					if (text.canvas) {
						text.canvas.yCoordianetes = yCoordianetes;
					}
				});

				function onMouseMove(ev) {
					var activeItem = this.yCoordianetes.filter(function (coordinate) {
						return ev.offsetY >= coordinate.y - 4 && ev.offsetY <= coordinate.y + 4;
					});

					if (!activeItem.length) {
						toolTip.hide();
					}

					if (activeItem.length === 1 && activeItem[0].tooltip) {
						toolTip.setHtml(activeItem[0].tooltip);
						toolTip.showAt([ev.pageX + 15, ev.pageY + 25]);
					}
				}

				if (yCoordianetes.length && text && text.canvas && !text.canvas.mouseOverDefined) {
					var toolTip = Ext.create('Ext.tip.ToolTip', { trackMouse: true });
					text.canvas.mouseOverDefined = true;
					text.canvas.addEventListener("mousemove", onMouseMove, false);
					text.canvas.addEventListener("mouseout", function () {
						toolTip.hide();
					}, false);
				}
// ============================================ TOOLTIPS END ==========================================================
			} else if (docked === 'top' || docked === 'bottom') {
				me.iterate(majorTicks, function (position, labelText, i) {
					if (labelText === undefined) {
						return;
					}

					if (renderer) {
						text = Ext.callback(renderer, null,
							[axis, labelText, layoutContext, lastLabelText],
							0, axis);
					} else {
						text = segmenter.renderer(labelText, layoutContext, lastLabelText);
					}

					lastLabelText = labelText;
					label.setAttributes({
						text: String(text),
						translationX: surface.roundPixel(position * xx + dx)
					}, true);
					label.applyTransformations();
					thickness = Math.max(thickness, label.getBBox().height + tickPadding);

					fly = Ext.draw.Matrix.fly(label.attr.matrix.elements.slice(0));
					bbox = fly.prepend.apply(fly, labelInverseMatrix)
						.transformBBox(label.getBBox(true));

					if (lastBBox && !isBBoxIntersect(bbox, lastBBox, textPadding)) {
						return;
					}

					surface.renderSprite(label);
					lastBBox = bbox;
					textSize += bbox.width;
					textCount++;
				});
			} else if (docked === 'radial') {
				me.iterate(majorTicks, function (position, labelText, i) {
					if (labelText === undefined) {
						return;
					}

					if (renderer) {
						text = Ext.callback(renderer, null,
							[axis, labelText, layoutContext, lastLabelText],
							0, axis);
					} else {
						text = segmenter.renderer(labelText, layoutContext, lastLabelText);
					}

					lastLabelText = labelText;

					if (typeof text !== 'undefined') {
						label.setAttributes({
							text: String(text),
							translationX: attr.centerX - surface.roundPixel(position) /
								attr.max * attr.length * Math.cos(attr.baseRotation + Math.PI / 2),
							translationY: attr.centerY - surface.roundPixel(position) /
								attr.max * attr.length * Math.sin(attr.baseRotation + Math.PI / 2)
						}, true);

						label.applyTransformations();
						bbox = label.attr.matrix.transformBBox(label.getBBox(true));

						if (lastBBox && !isBBoxIntersect(bbox, lastBBox)) {
							return;
						}

						surface.renderSprite(label);
						lastBBox = bbox;
						textSize += bbox.width;
						textCount++;
					}
				});
			} else if (docked === 'angular') {
				labelOffset += attr.majorTickSize + attr.lineWidth * 0.5;
				me.iterate(majorTicks, function (position, labelText, i) {
					if (labelText === undefined) {
						return;
					}

					if (renderer) {
						text = Ext.callback(renderer, null,
							[axis, labelText, layoutContext, lastLabelText],
							0, axis);
					} else {
						text = segmenter.renderer(labelText, layoutContext, lastLabelText);
					}

					lastLabelText = labelText;
					thickness = Math.max(thickness,
						Math.max(attr.majorTickSize, attr.minorTickSize) +
						(attr.lineCap !== 'butt' ? attr.lineWidth * 0.5 : 0)
					);

					if (typeof text !== 'undefined') {
						angle = position / (attr.max + 1) * Math.PI * 2 + attr.baseRotation;

						label.setAttributes({
							text: String(text),
							translationX: attr.centerX + (attr.length + labelOffset) *
								Math.cos(angle),
							translationY: attr.centerY + (attr.length + labelOffset) *
								Math.sin(angle)
						}, true);

						label.applyTransformations();
						bbox = label.attr.matrix.transformBBox(label.getBBox(true));

						if (lastBBox && !isBBoxIntersect(bbox, lastBBox)) {
							return;
						}

						surface.renderSprite(label);
						lastBBox = bbox;
						textSize += bbox.width;
						textCount++;
					}
				});
			} else if (docked === 'gauge') {
				gaugeAngles = me.getGaugeAngles();
				labelOffset += attr.majorTickSize + attr.lineWidth * 0.5;
				me.iterate(majorTicks, function (position, labelText, i) {
					if (labelText === undefined) {
						return;
					}

					if (renderer) {
						text = Ext.callback(renderer, null,
							[axis, labelText, layoutContext, lastLabelText],
							0, axis);
					} else {
						text = segmenter.renderer(labelText, layoutContext, lastLabelText);
					}

					lastLabelText = labelText;

					if (typeof text !== 'undefined') {
						angle = (position - attr.min) / (attr.max - attr.min) * attr.totalAngle -
							attr.totalAngle + gaugeAngles.start;

						label.setAttributes({
							text: String(text),
							translationX: attr.centerX + (attr.length + labelOffset) *
								Math.cos(angle),
							translationY: attr.centerY + (attr.length + labelOffset) *
								Math.sin(angle)
						}, true);

						label.applyTransformations();
						bbox = label.attr.matrix.transformBBox(label.getBBox(true));

						if (lastBBox && !isBBoxIntersect(bbox, lastBBox)) {
							return;
						}

						surface.renderSprite(label);
						lastBBox = bbox;
						textSize += bbox.width;
						textCount++;
					}
				});
			}

			if (attr.enlargeEstStepSizeByText && textCount) {
				textSize /= textCount;
				textSize += tickPadding;
				textSize *= 2;

				if (attr.estStepSize < textSize) {
					attr.estStepSize = textSize;
				}
			}

			if (Math.abs(me.thickness - thickness) > 1) {
				me.thickness = thickness;
				attr.bbox.plain.dirty = true;
				attr.bbox.transform.dirty = true;
				me.doThicknessChanged();

				return false;
			}
		}
	}
});