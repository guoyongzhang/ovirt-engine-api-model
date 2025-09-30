/*
Copyright (c) 2015 Red Hat, Inc.

Licensed under the Apache License, Version 2.0 (the "License");
you may not use this file except in compliance with the License.
You may obtain a copy of the License at

  https://www.apache.org/licenses/LICENSE-2.0

Unless required by applicable law or agreed to in writing, software
distributed under the License is distributed on an "AS IS" BASIS,
WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
See the License for the specific language governing permissions and
limitations under the License.
*/

package services;

import annotations.Area;
import mixins.Follow;
import org.ovirt.api.metamodel.annotations.In;
import org.ovirt.api.metamodel.annotations.Out;
import org.ovirt.api.metamodel.annotations.Service;
import types.VmDevice;

/**
 * A service to manage individual VM device attached to a virtual machine.
 *
 * @author Guoyong Zhang <guoyong.zhang@oracle.com>
 * @date 25 Aug 2025
 * @status added
 */
@Service
@Area("Virtualization")
public interface VmVmDeviceService {

    /**
     * Retrieve information about particular VM device attached to given virtual machine.
     *
     * @author Guoyong Zhang <guoyong.zhang@oracle.com>
     * @date 25 Aug 2025
     * @status added
     */
    interface Get extends Follow {
        /**
         * Retrieved information about the VM device attached to given virtual machine.
         *
         * @author Guoyong Zhang <guoyong.zhang@oracle.com>
         * @date 25 Aug 2025
         * @status added
         */
        @Out VmDevice device();
    }
}
