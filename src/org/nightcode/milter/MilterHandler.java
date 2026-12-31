/*
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.nightcode.milter;

import org.jetbrains.annotations.Nullable;
import org.nightcode.milter.codec.MilterPacket;
import org.nightcode.milter.net.MilterGatewayManager;
import org.nightcode.milter.net.MilterPacketSender;

public interface MilterHandler extends MilterCommands {

  void abortSession(MilterContext context, @Nullable MilterPacket packet);

  void closeSession(MilterContext context);

  MilterContext createContext(MilterPacketSender sender);

  /**
   * Called by {@link MilterGatewayManager#close()} after the listening socket has been closed but before the open
   * sessions are. A handler which replies from its own threads can use this to finish the messages it has in flight
   * while their sessions are still open, while another server can already bind the address. It should return in a
   * bounded time since close() waits for it. The default implementation is a no-op.
   */
  default void drain() {
    // nothing to finish so no-op
  }
}
